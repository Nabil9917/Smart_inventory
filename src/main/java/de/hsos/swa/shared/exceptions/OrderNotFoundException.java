package de.hsos.swa.shared.exceptions;

/**
 * Exception thrown when an order is not found.
 *
 * @author Mohammed Al-ozair
 */
public class OrderNotFoundException extends RuntimeException {
    /**
     * Constructs a new OrderNotFoundException with the specified order ID.
     *
     * @param id The ID of the order that was not found.
     */
    public OrderNotFoundException(Long id) {
        super("Order with ID " + id + " not found.");
    }
}