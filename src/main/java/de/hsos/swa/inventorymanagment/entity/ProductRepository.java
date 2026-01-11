package de.hsos.swa.inventorymanagment.entity;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for managing {@link Product} entities.
 * Provides methods for CRUD operations on products.
 *
 * This interface follows a typical repository pattern to abstract
 * data access logic.
 *
 * @author Mohammed AL-ozair
 */
public interface ProductRepository {

    /**
     * Saves a new product or updates an existing product in the database.
     *
     * @param product the product entity to save
     * @return the saved product entity with any generated ID
     */
    Product save(Product product);

    /**
     * Finds a product by its unique identifier.
     *
     * @param id the ID of the product to find
     * @return an {@link Optional} containing the found product, or empty if not found
     */
    Optional<Product> findById(Long id);

    /**
     * Retrieves all products from the database.
     *
     * @return a list of all products, or an empty list if no products exist
     */
    List<Product> findAll();

    /**
     * Deletes a product by its unique identifier.
     *
     * @param id the ID of the product to delete
     * @return {@code true} if the product was successfully deleted, {@code false} otherwise
     */
    boolean delete(Long id);
}
