package de.hsos.swa.shared.dtos;

/**
 * Data Transfer Object (DTO) representing an item in an order.
 * <p>
 * This class is used to transfer order item data between different layers of the application.
 * It contains essential details such as the product ID, quantity, and an optional item ID.
 * </p>
 *
 * <p><b>Fields:</b></p>
 * <ul>
 *     <li>{@code id} - The unique identifier of the order item (optional).</li>
 *     <li>{@code productId} - The identifier of the product associated with this order item.</li>
 *     <li>{@code quantity} - The quantity of the product in the order.</li>
 * </ul>
 *
 * <p>This DTO is typically used for REST API communication and avoids exposing internal database models.</p>
 *
 * @author Nabeel Elamaireh
 */
public class OrderItemDTO {

    /**
     * The unique identifier of the order item.
     * <p>
     * This field may be {@code null} for newly created items before persistence.
     * </p>
     */
    public Long id;

    /**
     * The identifier of the product associated with this order item.
     */
    public Long productId;

    /**
     * The quantity of the product in the order.
     */
    public int quantity;

    /**
     * Default constructor.
     * <p>
     * Required for frameworks that use reflection-based instantiation (e.g., JSON serialization).
     * </p>
     */
    public OrderItemDTO() {}

    /**
     * Constructs a new {@link OrderItemDTO} with the specified product ID and quantity.
     *
     * @param productId the ID of the product
     * @param quantity  the quantity of the product in the order
     */
    public OrderItemDTO(Long productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    /**
     * Gets the order item ID.
     *
     * @return the order item ID (optional, may be {@code null})
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the order item ID.
     *
     * @param id the new order item ID
     */
    public void setId(Long id) {
        this.id = id;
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
     * Gets the quantity of the product in the order.
     *
     * @return the product quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the product in the order.
     *
     * @param quantity the new quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Returns a string representation of the order item.
     *
     * @return a formatted string containing product ID and quantity
     */
    @Override
    public String toString() {
        return "OrderItemDTO{" +
                "id=" + id +
                ", productId=" + productId +
                ", quantity=" + quantity +
                '}';
    }
}
