package de.hsos.swa.shared.dtos;

/**
 * Data Transfer Object (DTO) for inventory updates.
 * <p>
 * This class is used to transfer inventory update requests between different components.
 * It contains details about the product ID and the quantity to adjust (reduce or increase)
 * in the inventory system.
 * </p>
 *
 * <p><b>Fields:</b></p>
 * <ul>
 *     <li>{@code productId} - The identifier of the product whose inventory is being updated.</li>
 *     <li>{@code quantity} - The quantity to adjust in stock (can be positive or negative).</li>
 * </ul>
 *
 * <p>This DTO is typically used when an order is placed or canceled, triggering an inventory adjustment.</p>
 *
 * @author Nabeel Elamaireh
 */
public class InventoryUpdateDTO {

    /**
     * The identifier of the product whose inventory needs adjustment.
     */
    public Long productId;

    /**
     * The quantity to adjust in stock.
     * <p>
     * A positive value increases stock, while a negative value decreases it.
     * </p>
     */
    public int quantity;

    /**
     * Default constructor.
     * <p>
     * Required for frameworks that use reflection-based instantiation (e.g., JSON serialization).
     * </p>
     */
    public InventoryUpdateDTO() {
    }

    /**
     * Constructs a new {@link InventoryUpdateDTO} with the specified product ID and quantity.
     *
     * @param productId the ID of the product
     * @param quantity  the quantity to adjust (negative to decrease stock, positive to increase)
     */
    public InventoryUpdateDTO(Long productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    /**
     * Gets the product ID.
     *
     * @return the product ID
     */
    public Long getProductId() {
        return productId;
    }

    /**
     * Sets the product ID.
     *
     * @param productId the new product ID
     */
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    /**
     * Gets the quantity to adjust.
     *
     * @return the quantity adjustment value
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity to adjust.
     *
     * @param quantity the new quantity adjustment value
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Returns a string representation of the inventory update request.
     *
     * @return a formatted string containing product ID and quantity change
     */
    @Override
    public String toString() {
        return "InventoryUpdateDTO{" +
                "productId=" + productId +
                ", quantity=" + quantity +
                '}';
    }
}
