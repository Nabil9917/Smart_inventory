package de.hsos.swa.inventorymanagment.boundary.dtos;

/**
 * Data Transfer Object (DTO) for {@link de.hsos.swa.inventorymanagment.entity.Product}.
 * <p>
 * This DTO is used to transfer product data between different layers of the application,
 * such as the service and REST API layers. It contains only the necessary fields
 * and avoids exposing the full entity to external clients.
 * </p>
 *
 * @author Mohammed Al-ozair
 */
public class ProductDTO {

    /**
     * The unique identifier of the product.
     */
    private Long id;

    /**
     * The name of the product.
     */
    private String name;

    /**
     * A brief description of the product.
     */
    private String description;

    /**
     * Default constructor for frameworks that require a no-argument constructor.
     */
    public ProductDTO() {}

    /**
     * Constructs a new {@link ProductDTO} with the specified values.
     *
     * @param id          the unique identifier of the product (nullable for new products)
     * @param name        the name of the product
     * @param description a brief description of the product
     */
    public ProductDTO(Long id, String name, String description) {
        this.id = id;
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
     * Sets the unique identifier of the product.
     *
     * @param id the product ID to set
     */
    public void setId(Long id) {
        this.id = id;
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
     * @param name the product name to set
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
     * @param description the product description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }
}
