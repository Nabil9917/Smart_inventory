package de.hsos.swa.shared.dtos;

import java.time.LocalDate;
import java.util.List;

/**
 * Data Transfer Object (DTO) representing an order.
 * <p>
 * This class is used to transfer order data between different layers of the application.
 * It contains essential order details such as order date, delivery date, status,
 * and a list of associated order items.
 * </p>
 *
 * <p><b>Fields:</b></p>
 * <ul>
 *     <li>{@code orderId} - The unique identifier of the order.</li>
 *     <li>{@code orderDate} - The date when the order was placed.</li>
 *     <li>{@code deliveryDate} - The expected delivery date.</li>
 *     <li>{@code status} - The current status of the order.</li>
 *     <li>{@code items} - A list of order items included in the order.</li>
 * </ul>
 *
 * <p>This DTO is typically used for REST API communication and avoids exposing
 * internal database models.</p>
 *
 * @author Nabeel Elamaireh
 */
public class OrderDTO {

    /**
     * The unique identifier of the order.
     */
    public Long orderId;

    /**
     * The date when the order was placed.
     */
    public LocalDate orderDate;

    /**
     * The expected delivery date of the order.
     */
    public LocalDate deliveryDate;

    /**
     * The current status of the order as a string.
     * <p>
     * This should match one of the values from {@code OrderStatus} enumeration.
     * </p>
     */
    public String status;

    /**
     * A list of order items associated with this order.
     */
    public List<OrderItemDTO> items;

    /**
     * Default constructor.
     * <p>
     * Required for frameworks that use reflection-based instantiation (e.g., JSON serialization).
     * </p>
     */
    public OrderDTO() {}

    /**
     * Constructs a new {@link OrderDTO} with the specified details.
     *
     * @param orderId      the unique order ID
     * @param orderDate    the date when the order was placed
     * @param deliveryDate the expected delivery date
     * @param status       the status of the order
     * @param items        the list of order items
     */
    public OrderDTO(Long orderId, LocalDate orderDate, LocalDate deliveryDate, String status, List<OrderItemDTO> items) {
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.deliveryDate = deliveryDate;
        this.status = status;
        this.items = items;
    }

    /**
     * Gets the order ID.
     *
     * @return the order ID
     */
    public Long getOrderId() {
        return orderId;
    }

    /**
     * Sets the order ID.
     *
     * @param orderId the new order ID
     */
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    /**
     * Gets the order date.
     *
     * @return the order date
     */
    public LocalDate getOrderDate() {
        return orderDate;
    }

    /**
     * Sets the order date.
     *
     * @param orderDate the new order date
     */
    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    /**
     * Gets the delivery date.
     *
     * @return the delivery date
     */
    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    /**
     * Sets the delivery date.
     *
     * @param deliveryDate the new delivery date
     */
    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    /**
     * Gets the current status of the order.
     *
     * @return the order status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the order status.
     *
     * @param status the new order status
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Gets the list of order items.
     *
     * @return the list of order items
     */
    public List<OrderItemDTO> getItems() {
        return items;
    }

    /**
     * Sets the list of order items.
     *
     * @param items the new list of order items
     */
    public void setItems(List<OrderItemDTO> items) {
        this.items = items;
    }

    /**
     * Returns a string representation of the order.
     *
     * @return a formatted string containing order details
     */
    @Override
    public String toString() {
        return "OrderDTO{" +
                "orderId=" + orderId +
                ", orderDate=" + orderDate +
                ", deliveryDate=" + deliveryDate +
                ", status='" + status + '\'' +
                ", items=" + (items != null ? items.size() : 0) +
                '}';
    }
}
