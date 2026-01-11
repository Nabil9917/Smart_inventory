package de.hsos.swa.inventorymanagment.control;

import de.hsos.swa.inventorymanagment.boundary.dtos.ProductDTO;
import jakarta.transaction.Transactional;
import java.util.List;

/**
 * Service interface for managing {@link ProductDTO} entities.
 * This interface defines the business logic for handling products,
 * including creation, retrieval, updating, and deletion.
 * <p>
 * It follows the service layer pattern to decouple business logic
 * from the persistence layer.
 * </p>
 *
 * @author Mohammed Al-ozair
 */
public interface ProductService {

    /**
     * Creates a new product in the inventory.
     * <p>
     * This method is transactional, ensuring atomicity of the operation.
     * </p>
     *
     * @param dto the {@link ProductDTO} containing product details
     * @return the created product as a {@link ProductDTO}, including the generated ID
     */
        ProductDTO createProduct(ProductDTO dto);

    /**
     * Retrieves all products from the inventory.
     *
     * @return a list of all available products as {@link ProductDTO} objects
     */
    List<ProductDTO> getAllProducts();

    /**
     * Retrieves a product by its unique identifier.
     *
     * @param id the ID of the product to retrieve
     * @return the corresponding {@link ProductDTO} if found, otherwise {@code null}
     */
    ProductDTO getProductById(Long id);

    /**
     * Updates an existing product with new details.
     * <p>
     * If the product exists, its fields will be updated with values from
     * the provided {@link ProductDTO}. Otherwise, no action is performed.
     * </p>
     *
     * @param id  the ID of the product to update
     * @param dto the {@link ProductDTO} containing updated product details
     * @return the updated product as a {@link ProductDTO}, or {@code null} if not found
     */
    ProductDTO updateProduct(Long id, ProductDTO dto);

    /**
     * Deletes a product from the inventory by its unique identifier.
     * <p>
     * This method is transactional, ensuring that the delete operation is atomic.
     * </p>
     *
     * @param id the ID of the product to delete
     * @return {@code true} if the product was successfully deleted, {@code false} if not found
     */
    boolean deleteProduct(Long id);
}
