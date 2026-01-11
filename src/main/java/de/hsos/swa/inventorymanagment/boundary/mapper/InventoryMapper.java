package de.hsos.swa.inventorymanagment.boundary.mapper;

import de.hsos.swa.inventorymanagment.boundary.dtos.InventoryDTO;
import de.hsos.swa.inventorymanagment.boundary.dtos.ProductDTO;
import de.hsos.swa.inventorymanagment.entity.Inventory;
import de.hsos.swa.inventorymanagment.entity.Product;

/**
 * Utility class for mapping between {@link Inventory} entities and {@link InventoryDTO} objects.
 * <p>
 * This class provides methods to convert from the domain model to a DTO and vice versa,
 * ensuring separation of concerns between the persistence layer and external interfaces.
 * </p>
 *
 * @author Nabeel Elamaireh
 *
 */
public class InventoryMapper {

    /**
     * Converts an {@link Inventory} entity to an {@link InventoryDTO}.
     * <p>
     * This method ensures that the associated {@link Product} is also converted
     * into a {@link ProductDTO} to prevent exposing the entity layer directly.
     * </p>
     *
     * @param inventory the inventory entity to convert
     * @return the corresponding {@link InventoryDTO}, or {@code null} if the input is {@code null}
     */
    public static InventoryDTO toDTO(Inventory inventory) {
        if (inventory == null) {
            return null;
        }

        Product product = inventory.getProduct();
        ProductDTO productDTO = (product != null)
                ? new ProductDTO(product.getId(), product.getName(), product.getDescription())
                : null;

        return new InventoryDTO(
                inventory.getId(),
                productDTO,
                inventory.getQuantity(),
                inventory.getMinStock(),
                inventory.getLocation()
        );
    }

    /**
     * Converts an {@link InventoryDTO} to an {@link Inventory} entity.
     * <p>
     * This method ensures that the associated {@link ProductDTO} is converted
     * into a {@link Product} entity for persistence.
     * </p>
     *
     * @param inventoryDTO the inventory DTO to convert
     * @return the corresponding {@link Inventory} entity, or {@code null} if the input is {@code null}
     */
    public static Inventory toEntity(InventoryDTO inventoryDTO) {
        if (inventoryDTO == null) {
            return null;
        }

        ProductDTO productDTO = inventoryDTO.getProduct();
        Product product = (productDTO != null)
                ? new Product(productDTO.getName(), productDTO.getDescription())
                : null;

        return new Inventory(
                product,
                inventoryDTO.getQuantity(),
                inventoryDTO.getMinStock(),
                inventoryDTO.getLocation()
        );
    }
}
