package de.hsos.swa.ordermanagment.entity;

import jakarta.persistence.*;
import org.jetbrains.annotations.NotNull;
import java.time.LocalDate;
import java.util.List;

/**
 * Represents an order in the order management system.
 * <p>
 * Each order has an order date, a delivery date, a status, and a list of order items.
 * This entity is mapped to the {@code orders} table in the database.
 * </p>
 * <p>
 * The order items are managed using a {@code OneToMany} relationship, meaning that an order
 * can have multiple associated {@link OrderItem} entries.
 * </p>
 *
 * @author Mohammed Al-ozair
 */
@Entity
@Table(name = "orders")
public class Order {

    /**
     * The unique identifier of the order.
     * This ID is automatically generated using an identity strategy.
     */
    @NotNull
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The date when the order was placed.
     */
    private LocalDate orderDate;

    /**
     * The estimated or actual delivery date of the order.
     */
    private LocalDate deliveryDate;

    /**
     * The current status of the order (e.g., CREATED, PROCESSING, SHIPPED, DELIVERED, CANCELLED).
     * <p>
     * The status is stored as a string in the database using {@code EnumType.STRING}.
     * </p>
     */
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    /**
     * The list of items included in this order.
     * <p>
     * This establishes a {@code OneToMany} relationship between {@link Order} and {@link OrderItem}.
     * The cascade type is set to {@code ALL}, meaning that changes to the order
     * (such as deletion) will also affect its items.
     * </p>
     * <p>
     * The {@code orphanRemoval} flag ensures that when an order item is removed from the list,
     * it is also removed from the database.
     * </p>
     */
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "order_id")
    private List<OrderItem> items;

    /**
     * Default constructor required by JPA.
     */
    public Order() {}

    /**
     * Constructs a new {@link Order} instance with specified values.
     *
     * @param orderDate    the date when the order was placed
     * @param deliveryDate the expected delivery date of the order
     * @param status       the current status of the order
     * @param items        the list of order items associated with this order
     */
    public Order(LocalDate orderDate, LocalDate deliveryDate, OrderStatus status, List<OrderItem> items) {
        this.orderDate = orderDate;
        this.deliveryDate = deliveryDate;
        this.status = status;
        this.items = items;
    }

    /**
     * Gets the unique identifier of the order.
     *
     * @return the order ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Gets the order date.
     *
     * @return the date when the order was placed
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
     * @return the estimated or actual delivery date of the order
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
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Sets the order status.
     *
     * @param status the new order status
     */
    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /**
     * Gets the list of items in this order.
     *
     * @return the list of order items
     */
    public List<OrderItem> getItems() {
        return items;
    }

    /**
     * Sets the list of items in this order.
     *
     * @param items the new list of order items
     */
    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    /**
     * Returns a string representation of the order.
     *
     * @return a string containing order details
     */
    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", orderDate=" + orderDate +
                ", deliveryDate=" + deliveryDate +
                ", status=" + status +
                ", items=" + items +
                '}';
    }
}
