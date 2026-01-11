package de.hsos.swa.inventorymanagment.gateway;

import de.hsos.swa.inventorymanagment.entity.Inventory;
import de.hsos.swa.inventorymanagment.entity.InventoryRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of {@link InventoryRepository} using JPA with {@link EntityManager}.
 * <p>
 * This repository provides CRUD operations for managing {@link Inventory} entities
 * in the persistence layer.
 * </p>
 *
 * <p>
 * It is marked as {@code @ApplicationScoped} to ensure a single instance
 * is used throughout the application lifecycle.
 * </p>
 *
 * @author Nabeel Elamaireh
 *
 */
@ApplicationScoped
public class InventoryRepositoryImpl implements InventoryRepository {

    /**
     * The JPA {@link EntityManager} used for database interactions.
     * It is automatically managed by the application.
     */
    @PersistenceContext
    EntityManager entityManager;

    /**
     * Saves a new inventory item or updates an existing one.
     * <p>
     * If the inventory item has no ID, it is persisted as a new entry.
     * Otherwise, the existing entity is merged with the new values.
     * </p>
     *
     * @param inventory the inventory entity to save or update
     * @return the saved or updated {@link Inventory} entity
     */
    @Override
    public Inventory save(Inventory inventory) {
        if (inventory.getId() == null) {
            entityManager.persist(inventory);
            return inventory;
        } else {
            return entityManager.merge(inventory);
        }
    }

    /**
     * Finds an inventory item by its unique identifier.
     * <p>
     * If the ID is {@code null}, an {@link IllegalArgumentException} is thrown.
     * If no entity is found, an empty {@link Optional} is returned.
     * </p>
     *
     * @param id the ID of the inventory item to retrieve
     * @return an {@link Optional} containing the found inventory item, or an empty {@link Optional} if not found
     * @throws IllegalArgumentException if the provided ID is {@code null}
     */
    @Override
    public Optional<Inventory> findById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("InventoryRepository.findById: ID darf nicht null sein.");
        }
        Inventory inventory = entityManager.find(Inventory.class, id);
        return Optional.ofNullable(inventory);
    }


    /**
     * Finds the inventory record associated with the given product ID.
     *
     * <p>This method queries the Inventory table to retrieve the inventory entry
     * linked to the specified product ID. If multiple inventory records exist for
     * the product, only the first result is returned. If no inventory entry is found,
     * an empty {@code Optional} is returned.</p>
     *
     * @param productId The ID of the product whose inventory record is being searched.
     * @return An {@code Optional<Inventory>} containing the inventory entry if found, or empty if no match exists.
     */
    public Optional<Inventory> findByProductId(Long productId) {
        List<Inventory> result = entityManager.createQuery(
                        "SELECT i FROM Inventory i WHERE i.product.id = :productId", Inventory.class)
                .setParameter("productId", productId)
                .getResultList();

        return result.stream().findFirst();
    }




    /**
     * Retrieves all inventory items from the database.
     *
     * @return a list of all {@link Inventory} entities, or an empty list if none exist
     */
    @Override
    public List<Inventory> findAll() {
        return entityManager.createQuery("SELECT i FROM Inventory i", Inventory.class)
                .getResultList();
    }

    /**
     * Deletes an inventory item by its unique identifier.
     * <p>
     * If the inventory item exists, it is removed from the database.
     * </p>
     *
     * @param inventoryId the ID of the inventory item to delete
     * @return {@code true} if the item was successfully deleted, {@code false} if not found
     */
    @Override
    public boolean delete(Long inventoryId) {
        Inventory inventory = entityManager.find(Inventory.class, inventoryId);
        if (inventory != null) {
            entityManager.remove(inventory);
            return true;
        }
        return false;
    }
}
