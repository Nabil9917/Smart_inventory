package de.hsos.swa.shared.exceptions;

/**
 * Exception thrown when an inventory entry is not found.
 *
 * @author Mohammed Al-ozair
 */
public class InventoryNotFoundException extends RuntimeException {
    /**
     * Constructs a new InventoryNotFoundException with the specified inventory ID.
     *
     * @param id The ID of the inventory entry that was not found.
     */
    public InventoryNotFoundException(Long id) {
        super("Inventory with ID " + id + " not found.");
    }
}