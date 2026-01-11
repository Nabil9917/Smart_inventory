package de.hsos.swa.ordermanagment.boundary.mapper;

import de.hsos.swa.ordermanagment.boundary.dtos.OrderDTO;
import de.hsos.swa.ordermanagment.boundary.dtos.OrderItemDTO;
import de.hsos.swa.ordermanagment.entity.Order;
import de.hsos.swa.ordermanagment.entity.OrderItem;
import de.hsos.swa.ordermanagment.entity.OrderStatus;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class for mapping between domain entities and DTOs.
 * <p>
 * This class provides methods for converting between {@link Order} and {@link OrderDTO},
 * as well as between {@link OrderItem} and {@link OrderItemDTO}.
 * </p>
 *
 * <p><b>Mapping operations:</b></p>
 * <ul>
 *     <li>{@link #toDomain(OrderDTO)} - Converts an OrderDTO to an Order entity.</li>
 *     <li>{@link #toDTO(Order)} - Converts an Order entity to an OrderDTO.</li>
 *     <li>{@link #toDomain(OrderItemDTO)} - Converts an OrderItemDTO to an OrderItem entity.</li>
 *     <li>{@link #toDTO(OrderItem)} - Converts an OrderItem entity to an OrderItemDTO.</li>
 * </ul>
 *
 * <p>These mappings ensure that database entities are properly transformed for REST API
 * communication while maintaining encapsulation.</p>
 *
 * @author Mohammed Al-ozair
 */
public class OrderMapper {

    /**
     * Converts an {@link OrderDTO} to an {@link Order} entity.
     * <p>
     * This method maps the order status from a string representation
     * to an {@link OrderStatus} enum and converts the list of {@link OrderItemDTO}
     * to a list of {@link OrderItem} entities.
     * </p>
     *
     * @param dto the {@link OrderDTO} to convert
     * @return the corresponding {@link Order} entity
     */
    public static Order toDomain(OrderDTO dto) {
        List<OrderItem> items = dto.getItems().stream()
                .map(OrderMapper::toDomain)
                .collect(Collectors.toList());

        return new Order(
                dto.getOrderDate(),
                dto.getDeliveryDate(),
                OrderStatus.valueOf(dto.getStatus()),
                items
        );
    }

    /**
     * Converts an {@link Order} entity to an {@link OrderDTO}.
     * <p>
     * This method maps the {@link OrderStatus} enum to its string representation
     * and converts the list of {@link OrderItem} entities to a list of {@link OrderItemDTO}.
     * </p>
     *
     * @param order the {@link Order} entity to convert
     * @return the corresponding {@link OrderDTO}
     */
    public static OrderDTO toDTO(Order order) {
        List<OrderItemDTO> items = order.getItems().stream()
                .map(OrderMapper::toDTO)
                .collect(Collectors.toList());

        return new OrderDTO(
                order.getId(),
                order.getOrderDate(),
                order.getDeliveryDate(),
                order.getStatus().name(),
                items
        );
    }

    /**
     * Converts an {@link OrderItemDTO} to an {@link OrderItem} entity.
     *
     * @param dto the {@link OrderItemDTO} to convert
     * @return the corresponding {@link OrderItem} entity
     */
    public static OrderItem toDomain(OrderItemDTO dto) {
        return new OrderItem(dto.getProductId(), dto.getQuantity());
    }

    /**
     * Converts an {@link OrderItem} entity to an {@link OrderItemDTO}.
     *
     * @param item the {@link OrderItem} entity to convert
     * @return the corresponding {@link OrderItemDTO}
     */
    public static OrderItemDTO toDTO(OrderItem item) {
        return new OrderItemDTO(item.getProductId(), item.getQuantity());
    }
}
