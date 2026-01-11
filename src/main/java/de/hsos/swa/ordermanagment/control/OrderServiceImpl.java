package de.hsos.swa.ordermanagment.control;

import de.hsos.swa.ordermanagment.boundary.dtos.OrderDTO;
import de.hsos.swa.ordermanagment.boundary.mapper.OrderMapper;
import de.hsos.swa.ordermanagment.entity.Order;
import de.hsos.swa.ordermanagment.entity.OrderItem;
import de.hsos.swa.ordermanagment.entity.OrderRepository;
import de.hsos.swa.ordermanagment.entity.OrderStatus;
import de.hsos.swa.shared.dtos.InventoryUpdateDTO;
import de.hsos.swa.shared.exceptions.InsufficientStockException;
import de.hsos.swa.shared.exceptions.OrderNotFoundException;
import de.hsos.swa.shared.exceptions.InvalidInputException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of the {@link OrderService} interface.
 * Handles order creation, retrieval, updating, and deletion,
 * while ensuring inventory is updated accordingly.
 *
 * @author Nabeel Elamaireh, Mohammed Al-ozair
 */
@ApplicationScoped
public class OrderServiceImpl implements OrderService {

    private static final Logger LOG = Logger.getLogger(OrderServiceImpl.class);

    @Inject
    OrderRepository orderRepository;

    @Inject
    Event<InventoryUpdateDTO> inventoryUpdateEvent;

    /**
     * Creates a new order and updates the inventory.
     *
     * @param dto The order data transfer object containing order details.
     * @return The created order as a DTO.
     * @throws InvalidInputException If the order data is invalid.
     * @throws InsufficientStockException If there is not enough stock for the requested products.
     */
    @Transactional
    @Override
    public OrderDTO createOrder(OrderDTO dto) {
        try {
            if (dto == null || dto.getItems() == null || dto.getItems().isEmpty()) {
                throw new InvalidInputException("Order items cannot be null or empty.");
            }

            Order order = OrderMapper.toDomain(dto);

            for (var item : order.getItems()) {
                InventoryUpdateDTO inventoryUpdate = new InventoryUpdateDTO(item.getProductId(), item.getQuantity());
                inventoryUpdateEvent.fire(inventoryUpdate);
                LOG.infof("Event fired for Inventory Update: Product ID %d, Quantity %d",
                        item.getProductId(), item.getQuantity());
            }

            order = orderRepository.save(order);
            LOG.infof("Order created with ID: %d", order.getId());
            return OrderMapper.toDTO(order);

        } catch (InsufficientStockException e) {
            LOG.errorf("Insufficient stock for order creation.");
            throw e;
        } catch (Exception e) {
            LOG.error("Error creating order: " + e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Retrieves all orders.
     *
     * @return A list of order DTOs.
     */
    @Transactional
    @Override
    public List<OrderDTO> getAllOrders() {
        try {
            List<Order> orders = orderRepository.findAll();
            LOG.infof("Retrieved all orders. Total count: %d", orders.size());
            return orders.stream().map(OrderMapper::toDTO).collect(Collectors.toList());
        } catch (Exception e) {
            LOG.error("Error retrieving orders: " + e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Retrieves an order by ID.
     *
     * @param id The order ID.
     * @return The order DTO.
     * @throws OrderNotFoundException If no order with the given ID exists.
     */
    @Transactional
    @Override
    public OrderDTO getOrderById(Long id) {
        try {
            Order order = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
            LOG.infof("Retrieved order with ID: %d, Status: %s", order.getId(), order.getStatus());
            return OrderMapper.toDTO(order);
        } catch (Exception e) {
            LOG.error("Error retrieving order: " + e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Updates an existing order and adjusts inventory accordingly.
     *
     * @param id  The order ID.
     * @param dto The new order details.
     * @return The updated order DTO.
     * @throws OrderNotFoundException If no order with the given ID exists.
     * @throws InvalidInputException If the provided data is invalid.
     * @throws InsufficientStockException If there is not enough stock.
     */
    @Transactional
    @Override
    public OrderDTO updateOrder(Long id, OrderDTO dto) {
        try {
            if (dto == null || dto.getItems() == null || dto.getItems().isEmpty()) {
                throw new InvalidInputException("Order items cannot be null or empty.");
            }

            Order order = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
            restoreInventory(order);

            order.setOrderDate(dto.getOrderDate());
            order.setDeliveryDate(dto.getDeliveryDate());
            order.setStatus(OrderStatus.valueOf(dto.getStatus()));

            List<OrderItem> newItems = dto.getItems().stream().map(OrderMapper::toDomain).collect(Collectors.toList());
            order.getItems().clear();
            order.getItems().addAll(newItems);

            order = orderRepository.save(order);
            LOG.infof("Order updated with ID: %d, New Status: %s", order.getId(), order.getStatus());

            for (OrderItem item : order.getItems()) {
                InventoryUpdateDTO inventoryUpdate = new InventoryUpdateDTO(item.getProductId(), item.getQuantity());
                inventoryUpdateEvent.fire(inventoryUpdate);
                LOG.infof("Event fired for Inventory Update: Product ID %d, Quantity %d", item.getProductId(), item.getQuantity());
            }

            return OrderMapper.toDTO(order);
        } catch (InsufficientStockException e) {
            LOG.errorf("Insufficient stock for order update.");
            throw e;
        } catch (Exception e) {
            LOG.error("Error updating order: " + e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Deletes an order and restores inventory if necessary.
     *
     * @param id The order ID.
     * @throws OrderNotFoundException If no order with the given ID exists.
     */
    @Transactional
    @Override
    public void deleteOrder(Long id) {
        try {
            Order order = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
            if (order.getStatus() != OrderStatus.SHIPPED && order.getStatus() != OrderStatus.DELIVERED) {
                restoreInventory(order);
            }
            orderRepository.delete(order);
            LOG.infof("Order deleted with ID: %d", order.getId());
        } catch (Exception e) {
            LOG.error("Error deleting order: " + e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Restores inventory when an order is canceled or updated.
     *
     * @param order The order whose inventory should be restored.
     */
    private void restoreInventory(Order order) {
        LOG.infof("Restoring inventory for Order ID: %d", order.getId());
        for (OrderItem item : order.getItems()) {
            InventoryUpdateDTO rollbackEvent = new InventoryUpdateDTO(item.getProductId(), -item.getQuantity());
            inventoryUpdateEvent.fire(rollbackEvent);
            LOG.infof("Inventory rollback: Product ID %d, Quantity %d", item.getProductId(), item.getQuantity());
        }
    }
}