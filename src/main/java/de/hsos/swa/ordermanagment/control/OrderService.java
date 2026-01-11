package de.hsos.swa.ordermanagment.control;

import de.hsos.swa.ordermanagment.boundary.dtos.OrderDTO;
import java.util.List;

/**
 * Service interface for managing orders.
 * <p>
 * This interface defines the operations for handling orders in the system,
 * including order creation, retrieval, updating, and deletion.
 * </p>
 *
 * <p><b>Features:</b></p>
 * <ul>
 *     <li>Create a new order ({@link #createOrder(OrderDTO)})</li>
 *     <li>Retrieve all orders ({@link #getAllOrders()})</li>
 *     <li>Find a specific order by ID ({@link #getOrderById(Long)})</li>
 *     <li>Update an existing order ({@link #updateOrder(Long, OrderDTO)})</li>
 *     <li>Delete an order ({@link #deleteOrder(Long)})</li>
 * </ul>
 *
 * <p>
 * Implementations of this interface handle the business logic for managing
 * orders and ensure necessary validations before performing database operations.
 * </p>
 *
 * @author Nabeel Elamaireh,Mohammed Al-ozair
 */
public interface OrderService {

    /**
     * Creates a new order.
     * <p>
     * The order must contain at least one item. After creation, the order will be persisted
     * and inventory updates will be triggered accordingly.
     * </p>
     *
     * @param dto the {@link OrderDTO} containing the details of the new order
     * @return the created order as {@link OrderDTO}
     * @throws IllegalArgumentException if the input is invalid (e.g., missing items)
     */
    OrderDTO createOrder(OrderDTO dto);

    /**
     * Retrieves all orders.
     * <p>
     * Returns a list of all orders currently stored in the system.
     * If no orders exist, an empty list is returned.
     * </p>
     *
     * @return a list of {@link OrderDTO} representing all orders
     */
    List<OrderDTO> getAllOrders();

    /**
     * Retrieves an order by its unique identifier.
     * <p>
     * If the order does not exist, an exception may be thrown.
     * </p>
     *
     * @param id the unique identifier of the order
     * @return the corresponding {@link OrderDTO}
     * @throws IllegalArgumentException if the order is not found
     */
    OrderDTO getOrderById(Long id);

    /**
     * Updates an existing order.
     * <p>
     * This method allows updating order details such as status, delivery date,
     * and the list of items. Inventory updates are triggered if necessary.
     * </p>
     *
     * @param id  the order ID to update
     * @param dto the updated {@link OrderDTO}
     * @return the updated order as {@link OrderDTO}
     * @throws IllegalArgumentException if the order does not exist or the input is invalid
     */
    OrderDTO updateOrder(Long id, OrderDTO dto);

    /**
     * Deletes an order by its ID.
     * <p>
     * If the order exists, it will be removed from the system. Inventory may be restored
     * if the order was not yet delivered.
     * </p>
     *
     * @param id the unique identifier of the order to be deleted
     * @throws IllegalArgumentException if the order does not exist
     */
    void deleteOrder(Long id);
}
