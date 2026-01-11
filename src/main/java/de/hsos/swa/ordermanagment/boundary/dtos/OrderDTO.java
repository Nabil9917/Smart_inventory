package de.hsos.swa.ordermanagment.boundary.dtos;

import java.time.LocalDate;
import java.util.List;

/**
 * Data Transfer Object (DTO) representing an order.
 * <p>
 * This class is used to transfer order data between the frontend and backend services.
 * It contains essential order details such as order date, delivery date, status,
 * and associated order items.
 * </p>
 *
 * <p><b>Fields:</b></p>
 * <ul>
 *     <li>{@code id} - The unique identifier of the order.</li>
 *     <li>{@code orderDate} - The date when the order was placed.</li>
 *     <li>{@code deliveryDate} - The expected delivery date.</li>
 *     <li>{@code status} - The current status of the order.</li>
 *     <li>{@code items} - The list of items included in the order.</li>
 * </ul>
 *
 * <p>Instances of this class do not contain business logic and are meant purely for data exchange.</p>
 *
 * @author Mohammed Al-ozair

 */
public class OrderDTO {

    /**
     * The unique identifier of the order.
     */
    private Long id;

    /**
     * The date when the order was placed.
     */
    private LocalDate orderDate;

    /**
     * The expected delivery date of the order.
     */
    private LocalDate deliveryDate;

    /**
     * The current status of the order as a string.
     * <p>
     * The possible values should align with {@code OrderStatus} enum.
     * </p>
     */
    private String status;

    /**
     * The list of items associated with this order.
     */
    private List<OrderItemDTO> items;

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
     * @param id           the unique order ID
     * @param orderDate    the date when the order was placed
     * @param deliveryDate the expected delivery date
     * @param status       the status of the order
     * @param items        the list of order items
     */
    public OrderDTO(Long id, LocalDate orderDate, LocalDate deliveryDate, String status, List<OrderItemDTO> items) {
        this.id = id;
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
    public Long getId() {
        return id;
    }

    /**
     * Sets the order ID.
     *
     * @param id the new order ID
     */
    public void setId(Long id) {
        this.id = id;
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
}
