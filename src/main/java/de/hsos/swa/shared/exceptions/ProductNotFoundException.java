package de.hsos.swa.shared.exceptions;

/**
 * Exception thrown when a product is not found.
 *
 * @author Mohammed Al-ozair
 */
public class ProductNotFoundException extends RuntimeException {
    /**
     * Constructs a new ProductNotFoundException with the specified product ID.
     *
     * @param id The ID of the product that was not found.
     */
    public ProductNotFoundException(Long id) {
        super("Product with ID " + id + " not found.");
    }
}