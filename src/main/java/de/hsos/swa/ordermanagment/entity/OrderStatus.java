package de.hsos.swa.ordermanagment.entity;

/**
 * Enum representing the different statuses of an order in the order management system.
 * <p>
 * An order can go through various stages from creation to delivery or cancellation.
 * These statuses help track the progress of an order.
 * </p>
 *
 * <p><b>Possible statuses:</b></p>
 * <ul>
 *     <li>{@link #CREATED} - The order has been created but not yet processed.</li>
 *     <li>{@link #PROCESSING} - The order is being prepared and processed.</li>
 *     <li>{@link #SHIPPED} - The order has been shipped to the customer.</li>
 *     <li>{@link #DELIVERED} - The order has been successfully delivered.</li>
 *     <li>{@link #CANCELLED} - The order has been cancelled.</li>
 * </ul>
 *
 * @author Mohammed Al-ozair
 */
public enum OrderStatus {


    CREATED,

    /**
     * The order is currently being prepared and processed.
     */
    PROCESSING,

    /**
     * The order has been shipped to the customer.
     */
    SHIPPED,

    /**
     * The order has been successfully delivered.
     */
    DELIVERED,

    /**
     * The order has been cancelled and will not be processed further.
     */
    CANCELLED;
}
