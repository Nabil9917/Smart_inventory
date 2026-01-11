package de.hsos.swa.inventorymanagment.boundary.dtos;

/**
 * Data Transfer Object (DTO) for {@link de.hsos.swa.inventorymanagment.entity.Inventory}.
 * <p>
 * This DTO is used to transfer inventory data between different layers of the application,
 * such as the service and REST API layers. It includes details about the inventory,
 * including the associated product, stock quantity, and warehouse location.
 * </p>
 *
 * @author Nabeel Elamaireh
 */
public class InventoryDTO {

    /**
     * The unique identifier of the inventory record.
     */
    private Long id;

    /**
     * The product associated with this inventory entry.
     */
    private ProductDTO product;

    /**
     * The current stock quantity of the product in this inventory.
     */
    private int quantity;

    /**
     * The minimum required stock level before a restock is needed.
     */
    private int minStock;

    /**
     * The location of the product within the warehouse.
     */
    private int location;

    /**
     * Default constructor required for frameworks that require a no-argument constructor.
     */
    public InventoryDTO() {}

    /**
     * Constructs a new {@link InventoryDTO} with the specified values.
     *
     * @param id        the unique identifier of the inventory (nullable for new entries)
     * @param product   the product associated with this inventory
     * @param quantity  the current quantity in stock
     * @param minStock  the minimum required stock level
     * @param location  the storage location of the product in the warehouse
     */
    public InventoryDTO(Long id, ProductDTO product, int quantity, int minStock, int location) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
        this.minStock = minStock;
        this.location = location;
    }

    /**
     * Gets the unique identifier of the inventory entry.
     *
     * @return the inventory ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the inventory entry.
     *
     * @param id the inventory ID to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the associated product.
     *
     * @return the product linked to this inventory
     */
    public ProductDTO getProduct() {
        return product;
    }

    /**
     * Sets the associated product.
     *
     * @param product the product to associate with this inventory entry
     */
    public void setProduct(ProductDTO product) {
        this.product = product;
    }

    /**
     * Gets the current stock quantity.
     *
     * @return the quantity of the product in stock
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the current stock quantity.
     *
     * @param quantity the new stock quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the minimum stock level before restocking is required.
     *
     * @return the minimum stock level
     */
    public int getMinStock() {
        return minStock;
    }

    /**
     * Sets the minimum stock level.
     *
     * @param minStock the new minimum stock level
     */
    public void setMinStock(int minStock) {
        this.minStock = minStock;
    }

    /**
     * Gets the location of the product within the warehouse.
     *
     * @return the warehouse location code
     */
    public int getLocation() {
        return location;
    }

    /**
     * Sets the location of the product within the warehouse.
     *
     * @param location the new warehouse location code
     */
    public void setLocation(int location) {
        this.location = location;
    }

    /**
     * Returns a string representation of the inventory entry.
     *
     * @return a string containing inventory details
     */
    @Override
    public String toString() {
        return "InventoryDTO{" +
                "id=" + id +
                ", product=" + product +
                ", quantity=" + quantity +
                ", minStock=" + minStock +
                ", location=" + location +
                '}';
    }
}
