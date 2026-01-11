package de.hsos.swa.ordermanagment.entity;

import jakarta.persistence.*;
import org.jetbrains.annotations.NotNull;

/**
 * Represents an item within an order in the order management system.
 * <p>
 * Each order item is linked to a specific product via its {@code productId} and
 * tracks the quantity of that product in the order.
 * </p>
 * <p>
 * This entity is mapped to the {@code order_item} table in the database and is
 * associated with an {@link Order} through a {@code OneToMany} relationship.
 * </p>
 *
 * @author Mohammed Al-ozair
 * @version 1.0
 * @since 2024-02-16
 */
@Entity
@Table(name = "order_item")
public class OrderItem {

    /**
     * The unique identifier of the order item.
     * This ID is automatically generated using an identity strategy.
     */
    @Id
    @NotNull
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The ID of the product associated with this order item.
     * <p>
     * This field stores a reference to the product but does not enforce a direct relationship.
     * </p>
     */
    @NotNull
    private Long productId;

    /**
     * The quantity of the product included in this order item.
     */
    private int quantity;

    /**
     * Default constructor required by JPA.
     */
    public OrderItem() {}

    /**
     * Constructs a new {@link OrderItem} with the specified product ID and quantity.
     *
     * @param productId the ID of the associated product
     * @param quantity  the quantity of the product in this order item
     */
    public OrderItem(Long productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    /**
     * Gets the unique identifier of the order item.
     *
     * @return the order item ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Gets the ID of the associated product.
     *
     * @return the product ID
     */
    public Long getProductId() {
        return productId;
    }

    /**
     * Sets the ID of the associated product.
     *
     * @param productId the new product ID
     */
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    /**
     * Gets the quantity of the product in this order item.
     *
     * @return the product quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the product in this order item.
     *
     * @param quantity the new quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Returns a string representation of the order item.
     *
     * @return a string containing order item details
     */
    @Override
    public String toString() {
        return "OrderItem{" +
                "id=" + id +
                ", productId=" + productId +
                ", quantity=" + quantity +
                '}';
    }
}
