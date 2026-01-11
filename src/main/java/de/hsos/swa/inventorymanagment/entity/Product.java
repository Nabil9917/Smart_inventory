package de.hsos.swa.inventorymanagment.entity;

import jakarta.persistence.*;
import org.jetbrains.annotations.NotNull;

/**
 * Represents a product in the inventory system.
 * This entity is managed by JPA and mapped to a database table.
 *
 * @author Mohammed Al-ozair
 */
@Entity
public class Product {

    /**
     * The unique identifier for a product, generated automatically.
     */
    @NotNull
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The name of the product. Cannot be null.
     */
    @Column(nullable = false)
    private String name;

    /**
     * A brief description of the product.
     */
    private String description;

    /**
     * Default constructor required by JPA.
     */
    public Product() {}

    /**
     * Constructs a new Product with the specified name and description.
     *
     * @param name        the name of the product
     * @param description a brief description of the product
     */
    public Product(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /**
     * Gets the unique identifier of the product.
     *
     * @return the product ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Gets the name of the product.
     *
     * @return the product name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     *
     * @param name the new product name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the description of the product.
     *
     * @return the product description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the product.
     *
     * @param description the new product description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns a string representation of the product.
     *
     * @return a formatted string containing product details
     */
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
