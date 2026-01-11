package de.hsos.swa.inventorymanagment.gateway;

import de.hsos.swa.inventorymanagment.entity.Product;
import de.hsos.swa.inventorymanagment.entity.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of {@link Product Repository} using JPA with {@link EntityManager}.
 * Provides database access operations for the {@link Product} entity.
 *
 * This class is marked as {@code @ApplicationScoped} to ensure a single instance
 * is used throughout the application lifecycle.
 *
 * @author Mohammed Al-ozair
 */
@ApplicationScoped
public class ProductRepositoryImpl implements ProductRepository {

    /**
     * The JPA {@link EntityManager} used for database interactions.
     * Injected automatically by CDI.
     */
    @Inject
    EntityManager em;

    /**
     * Saves a new product or updates an existing product in the database.
     * <p>
     * If the product does not have an ID, it will be persisted as a new entry.
     * Otherwise, the existing entity is merged.
     * </p>
     *
     * @param product the product entity to save or update
     * @return the saved or updated product entity
     */
    @Transactional
    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            em.persist(product);
            return product;
        } else {
            return em.merge(product);
        }
    }

    /**
     * Finds a product by its unique identifier.
     *
     * @param id the ID of the product to find
     * @return an {@link Optional} containing the found product, or an empty {@link Optional} if not found
     */
    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(em.find(Product.class, id));
    }

    /**
     * Retrieves all products from the database.
     *
     * @return a list of all available products, or an empty list if none exist
     */
    @Override
    public List<Product> findAll() {
        return em.createQuery("SELECT p FROM Product p", Product.class).getResultList();
    }

    /**
     * Deletes a product by its unique identifier.
     * <p>
     * If the product exists, it will be removed from the database.
     * </p>
     *
     * @param id the ID of the product to delete
     * @return {@code true} if the product was deleted successfully, {@code false} if not found
     */
    @Transactional
    @Override
    public boolean delete(Long id) {
        Product product = em.find(Product.class, id);
        if (product != null) {
            em.remove(product);
            return true;
        }
        return false;
    }
}
