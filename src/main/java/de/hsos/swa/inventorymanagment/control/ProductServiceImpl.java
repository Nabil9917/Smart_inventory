package de.hsos.swa.inventorymanagment.control;

import de.hsos.swa.inventorymanagment.entity.Inventory;
import de.hsos.swa.inventorymanagment.entity.InventoryRepository;
import de.hsos.swa.inventorymanagment.entity.Product;
import de.hsos.swa.inventorymanagment.entity.ProductRepository;
import de.hsos.swa.inventorymanagment.boundary.dtos.ProductDTO;
import de.hsos.swa.inventorymanagment.boundary.mapper.ProductMapper;
import de.hsos.swa.shared.exceptions.ProductInUseException;
import de.hsos.swa.shared.exceptions.ProductNotFoundException;
import de.hsos.swa.shared.exceptions.InvalidInputException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of {@link ProductService} that handles business logic for product management.
 * <p>
 * This service provides methods for creating, retrieving, updating, and deleting products.
 * It uses JPA for persistence and applies transaction management to modify operations.
 * </p>
 *
 * @author Mohammed Al-ozair
 */
@ApplicationScoped
public class ProductServiceImpl implements ProductService {

    /**
     * Logger instance for logging product operations.
     */
    private static final Logger LOG = Logger.getLogger(ProductServiceImpl.class);

    /**
     * The repository handling database operations for {@link Product} entities.
     */
    @Inject
    ProductRepository productRepository;

    /**
     * The repository handling database operations for {@link Inventory} entities.
     */
    @Inject
    InventoryRepository inventoryRepository;

    /**
     * Creates a new product and stores it in the database.
     * <p>
     * This method validates input before creating the product. If the provided data is invalid,
     * an {@link InvalidInputException} is thrown. The created product is logged.
     * </p>
     *
     * @param dto the {@link ProductDTO} containing product details
     * @return the created product as a {@link ProductDTO} with its generated ID
     * @throws InvalidInputException if product name or description is null
     */
    @Transactional
    @Override
    public ProductDTO createProduct(ProductDTO dto) {
        if (dto == null || dto.getName() == null || dto.getDescription() == null) {
            throw new InvalidInputException("Product name and description cannot be null.");
        }

        Product product = ProductMapper.toDomain(dto);
        product = productRepository.save(product);
        LOG.infof("Product created with ID: %d", product.getId());
        return ProductMapper.toDTO(product);
    }

    /**
     * Retrieves all products from the inventory.
     *
     * @return a list of all available products as {@link ProductDTO} objects
     */
    @Transactional
    @Override
    public List<ProductDTO> getAllProducts() {
        List<Product> products = productRepository.findAll();
        LOG.infof("Retrieved all products. Total count: %d", products.size());
        return products.stream()
                .map(ProductMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a product by its unique identifier.
     * <p>
     * If the product is not found, a {@link ProductNotFoundException} is thrown.
     * </p>
     *
     * @param productId the ID of the product to retrieve
     * @return the corresponding {@link ProductDTO} if found
     * @throws ProductNotFoundException if no product is found for the given ID
     */
    @Transactional
    @Override
    public ProductDTO getProductById(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
        LOG.infof("Retrieved product with ID: %d", productId);
        return ProductMapper.toDTO(product);
    }

    /**
     * Updates an existing product with new details.
     * <p>
     * If the product does not exist, a {@link ProductNotFoundException} is thrown.
     * If the input data is invalid, an {@link InvalidInputException} is thrown.
     * The update operation is transactional to ensure data consistency.
     * </p>
     *
     * @param id  the ID of the product to update
     * @param dto the {@link ProductDTO} containing updated product details
     * @return the updated product as a {@link ProductDTO}
     * @throws ProductNotFoundException if the product is not found
     * @throws InvalidInputException if the provided product name or description is null
     */
    @Transactional
    @Override
    public ProductDTO updateProduct(Long id, ProductDTO dto) {
        if (dto == null || dto.getName() == null || dto.getDescription() == null) {
            throw new InvalidInputException("Product name and description cannot be null.");
        }

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        ProductMapper.updateDomainFromDTO(dto, product);
        productRepository.save(product);
        LOG.infof("Product updated with ID: %d", id);
        return ProductMapper.toDTO(product);
    }

    /**
     * Löscht ein Produkt, falls es nicht in einem Lagerbestand existiert.
     *
     * @param productId Die ID des zu löschenden Produkts.
     * @return `true`, wenn das Produkt erfolgreich gelöscht wurde, ansonsten `false`.
     * @throws ProductNotFoundException Wenn das Produkt nicht gefunden wird.
     * @throws ProductInUseException Wenn das Produkt noch in einem Lagerbestand existiert.
     */
    @Transactional
    @Override
    public boolean deleteProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));

        // Überprüfen, ob das Produkt in einem Lagerbestand vorhanden ist
        if (!inventoryRepository.findByProductId(productId).isEmpty()) {
            throw new ProductInUseException(productId);
        }

        return productRepository.delete(productId);
    }
}
