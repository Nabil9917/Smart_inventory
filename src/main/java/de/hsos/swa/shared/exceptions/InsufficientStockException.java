package de.hsos.swa.shared.exceptions;

/**
 * Exception thrown when there is not enough stock for a product.
 *
 * @author Mohammed Al-ozair, Nabeel Elamaireh
 */
public class InsufficientStockException extends RuntimeException {
    /**
     * Constructs a new InsufficientStockException with the specified product ID.
     *
     * @param productId The ID of the product that has insufficient stock.
     */
    public InsufficientStockException(Long productId) {
        super("Not enough stock for Product ID " + productId + ".");
    }
}