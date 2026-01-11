package de.hsos.swa.ordermanagment.gateway;

import de.hsos.swa.ordermanagment.entity.Order;
import de.hsos.swa.ordermanagment.entity.OrderRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of the {@link OrderRepository} interface.
 * <p>
 * This repository provides CRUD operations for managing {@link Order} entities
 * using the {@link EntityManager} for persistence.
 * </p>
 *
 * <p><b>Implementation Details:</b></p>
 * <ul>
 *     <li>Orders are persisted using JPA.</li>
 *     <li>Transactions are handled using {@link Transactional} annotations.</li>
 *     <li>Supports operations to create, update, retrieve, and delete orders.</li>
 * </ul>
 *
 * @author Nabeel Elamaireh
 */
@ApplicationScoped
public class OrderRepositoryImpl implements OrderRepository {

    /**
     * The {@link EntityManager} used for database interactions.
     */
    @Inject
    EntityManager em;

    /**
     * Saves a new order or updates an existing one.
     * <p>
     * If the order does not have an ID, it is persisted as a new entry.
     * If an ID exists, the entity is merged to update its data.
     * </p>
     *
     * @param order the {@link Order} entity to save or update
     * @return the saved or updated {@link Order} entity
     */
    @Transactional
    @Override
    public Order save(Order order) {
        if (order.getId() == null) {
            em.persist(order);
            return order;
        } else {
            return em.merge(order);
        }
    }

    /**
     * Finds an order by its unique identifier.
     * <p>
     * If no order is found, an empty {@link Optional} is returned.
     * </p>
     *
     * @param id the unique identifier of the order
     * @return an {@link Optional} containing the found order, or empty if not found
     */
    @Override
    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(em.find(Order.class, id));
    }

    /**
     * Retrieves all orders from the database.
     *
     * @return a list of all {@link Order} entities, or an empty list if no orders exist
     */
    @Override
    public List<Order> findAll() {
        return em.createQuery("SELECT o FROM Order o", Order.class).getResultList();
    }

    /**
     * Deletes the specified order from the database.
     * <p>
     * If the entity is not managed, it is first merged before deletion.
     * This ensures the entity is in a managed state before calling {@code remove()}.
     * </p>
     *
     * @param order the {@link Order} entity to delete
     */
    @Transactional
    @Override
    public void delete(Order order) {
        if (!em.contains(order)) {
            order = em.merge(order);
        }
        em.remove(order);
    }
}
