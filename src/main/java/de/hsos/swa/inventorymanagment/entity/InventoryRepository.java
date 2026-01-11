package de.hsos.swa.inventorymanagment.entity;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for managing {@link Inventory} entities.
 * <p>
 * This interface defines the standard CRUD operations for inventory management,
 * providing methods to save, retrieve, and delete inventory records.
 * </p>
 * <p>
 * Implementations of this interface handle data persistence and retrieval.
 * </p>
 *
 * @author Nabeel Elamaireh
 */
public interface InventoryRepository {

    /**
     * Saves a new inventory item or updates an existing one.
     * <p>
     * If the inventory entry has no ID, it will be created as a new record.
     * Otherwise, the existing entity is updated.
     * </p>
     *
     * @param inventory the inventory entity to save or update
     * @return the saved or updated {@link Inventory} entity
     */
    Inventory save(Inventory inventory);

    /**
     * Finds an inventory item by its unique identifier.
     * <p>
     * If the inventory item is not found, an empty {@link Optional} is returned.
     * </p>
     *
     * @param id the unique identifier of the inventory item
     * @return an {@link Optional} containing the inventory item, or an empty {@link Optional} if not found
     */
    Optional<Inventory> findById(Long id);

    /**
     * Retrieves all inventory items.
     *
     * @return a list of all {@link Inventory} entities, or an empty list if no records exist
     */
    List<Inventory> findAll();

    /**
     * Deletes an inventory item by its unique identifier.
     * <p>
     * If the inventory entry exists, it will be removed from the database.
     * </p>
     *
     * @param inventoryId the ID of the inventory item to delete
     * @return {@code true} if the inventory item was deleted successfully, {@code false} if not found
     */
    boolean delete(Long inventoryId);


    /**
     * Sucht alle Inventarobjekte, die ein bestimmtes Produkt enthalten.
     *
     * @param productId Die ID des Produkts, das überprüft werden soll.
     * @return Eine Liste aller Inventarobjekte, die das angegebene Produkt enthalten.
     */
    Optional<Inventory> findByProductId(Long productId);

}
