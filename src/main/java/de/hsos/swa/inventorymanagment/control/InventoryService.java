package de.hsos.swa.inventorymanagment.control;

import de.hsos.swa.inventorymanagment.boundary.dtos.InventoryDTO;
import java.util.List;

/**
 * Service interface for managing inventory operations.
 * <p>
 * This service provides CRUD operations for inventory management, allowing
 * retrieval, creation, updating, and deletion of inventory records.
 * </p>
 * <p>
 * Implementations of this interface handle business logic before interacting
 * with the data persistence layer.
 * </p>
 *
 * @author Nabeel Elamaireh
 *
 *
 */
public interface InventoryService {

    /**
     * Retrieves all inventory records.
     *
     * @return a list of all {@link InventoryDTO} entries in the system
     */
    List<InventoryDTO> getAllInventory();

    /**
     * Retrieves inventory details by ID.
     *
     * @param id the ID of the inventory record
     * @return the corresponding {@link InventoryDTO}
     * @throws de.hsos.swa.shared.exceptions.InventoryNotFoundException if no inventory entry is found
     */
    InventoryDTO getInventoryById(Long id);

    /**
     * Creates a new inventory entry.
     * <p>
     * The created inventory entry must be linked to a valid product.
     * </p>
     *
     * @param inventoryDTO the inventory data transfer object
     * @return the created {@link InventoryDTO} entry
     * @throws de.hsos.swa.shared.exceptions.InvalidInputException if the provided product information is invalid
     * @throws de.hsos.swa.shared.exceptions.ProductNotFoundException if the referenced product does not exist
     */
    InventoryDTO createInventory(InventoryDTO inventoryDTO);

    /**
     * Updates an existing inventory record.
     *
     * @param id           the ID of the inventory record to update
     * @param inventoryDTO the updated inventory details
     * @return the updated {@link InventoryDTO}
     * @throws de.hsos.swa.shared.exceptions.InventoryNotFoundException if no inventory entry is found for the given ID
     */
    InventoryDTO updateInventory(Long id, InventoryDTO inventoryDTO);

    /**
     * Deletes an inventory record by ID.
     *
     * @param id the ID of the inventory record to delete
     * @return {@code true} if the deletion was successful, {@code false} otherwise
     * @throws de.hsos.swa.shared.exceptions.InventoryNotFoundException if the inventory record does not exist
     */
    boolean deleteInventory(Long id);


}
