package de.hsos.swa.ordermanagment.entity;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for managing {@link Order} entities.
 * <p>
 * This interface defines standard CRUD operations for interacting with orders in the database.
 * Implementations of this interface handle data persistence and retrieval.
 * </p>
 *
 * <p><b>Supported operations:</b></p>
 * <ul>
 *     <li>Save an order ({@link #save(Order)})</li>
 *     <li>Find an order by ID ({@link #findById(Long)})</li>
 *     <li>Retrieve all orders ({@link #findAll()})</li>
 *     <li>Delete an order ({@link #delete(Order)})</li>
 * </ul>
 *
 * @author Mohammed Al-ozair
 */
public interface OrderRepository {

    /**
     * Saves a new order or updates an existing one.
     * <p>
     * If the order does not have an ID, it will be persisted as a new record.
     * If an ID is present, the existing order is updated.
     * </p>
     *
     * @param order the {@link Order} entity to save or update
     * @return the saved or updated {@link Order} entity
     */
    Order save(Order order);

    /**
     * Finds an order by its unique identifier.
     * <p>
     * If the order does not exist, an empty {@link Optional} is returned.
     * </p>
     *
     * @param id the unique identifier of the order
     * @return an {@link Optional} containing the order, or an empty {@link Optional} if not found
     */
    Optional<Order> findById(Long id);

    /**
     * Retrieves all orders from the database.
     *
     * @return a list of all {@link Order} entities, or an empty list if no orders exist
     */
    List<Order> findAll();

    /**
     * Deletes the specified order from the database.
     * <p>
     * If the order does not exist, this method has no effect.
     * </p>
     *
     * @param order the {@link Order} entity to delete
     */
    void delete(Order order);
}
