package de.hsos.swa.inventorymanagment.control;

import de.hsos.swa.inventorymanagment.boundary.dtos.InventoryDTO;
import de.hsos.swa.inventorymanagment.boundary.dtos.ProductDTO;
import de.hsos.swa.inventorymanagment.boundary.mapper.InventoryMapper;
import de.hsos.swa.inventorymanagment.entity.Inventory;
import de.hsos.swa.inventorymanagment.entity.InventoryRepository;
import de.hsos.swa.inventorymanagment.entity.Product;
import de.hsos.swa.inventorymanagment.entity.ProductRepository;
import de.hsos.swa.shared.dtos.InventoryUpdateDTO;
import de.hsos.swa.shared.exceptions.InventoryNotFoundException;
import de.hsos.swa.shared.exceptions.ProductNotFoundException;
import de.hsos.swa.shared.exceptions.InvalidInputException;
import de.hsos.swa.shared.exceptions.InsufficientStockException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of {@link InventoryService} that manages inventory operations.
 * Handles retrieving, creating, updating, and deleting inventory items.
 *
 * @author Nabeel Elamaireh, Mohammed Al-ozair
 */
@ApplicationScoped
public class InventoryServiceImpl implements InventoryService {

    private static final Logger LOG = Logger.getLogger(InventoryServiceImpl.class);

    @Inject
    InventoryRepository inventoryRepository;

    @Inject
    ProductRepository productRepository;

    /**
     * Retrieves all inventory items.
     *
     * @return List of {@link InventoryDTO} representing all inventory items.
     */
    @Transactional
    @Override
    public List<InventoryDTO> getAllInventory() {
        List<Inventory> inventoryList = inventoryRepository.findAll();
        LOG.infof("Retrieved all inventory items. Total count: %d", inventoryList.size());
        return inventoryList.stream().map(InventoryMapper::toDTO).collect(Collectors.toList());
    }

    /**
     * Retrieves inventory details by ID.
     *
     * @param id The inventory ID.
     * @return The corresponding {@link InventoryDTO}.
     * @throws InventoryNotFoundException If no inventory with the given ID exists.
     */
    @Transactional
    @Override
    public InventoryDTO getInventoryById(Long id) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new InventoryNotFoundException(id));
        LOG.infof("Retrieved inventory with ID: %d", id);
        return InventoryMapper.toDTO(inventory);
    }

    /**
     * Creates a new inventory record.
     *
     * @param inventoryDTO The inventory data.
     * @return The created {@link InventoryDTO}.
     * @throws InvalidInputException If the provided product ID is null.
     * @throws ProductNotFoundException If the associated product does not exist.
     */
    @Transactional
    @Override
    public InventoryDTO createInventory(InventoryDTO inventoryDTO) {
        ProductDTO productDTO = inventoryDTO.getProduct();
        if (productDTO == null || productDTO.getId() == null) {
            throw new InvalidInputException("Product ID cannot be null.");
        }

        Product product = productRepository.findById(productDTO.getId())
                .orElseThrow(() -> new ProductNotFoundException(productDTO.getId()));

        Inventory inventory = InventoryMapper.toEntity(inventoryDTO);
        inventory.setProduct(product);
        inventory = inventoryRepository.save(inventory);
        LOG.infof("Inventory created with ID: %d", inventory.getId());
        return InventoryMapper.toDTO(inventory);
    }

    /**
     * Updates an existing inventory record.
     *
     * @param id The inventory ID.
     * @param inventoryDTO The new inventory details.
     * @return The updated {@link InventoryDTO}.
     * @throws InventoryNotFoundException If no inventory with the given ID exists.
     */
    @Transactional
    @Override
    public InventoryDTO updateInventory(Long id, InventoryDTO inventoryDTO) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new InventoryNotFoundException(id));

        inventory.setQuantity(inventoryDTO.getQuantity());
        inventory.setMinStock(inventoryDTO.getMinStock());
        inventory.setLocation(inventoryDTO.getLocation());

        inventory = inventoryRepository.save(inventory);
        LOG.infof("Inventory updated with ID: %d", id);
        return InventoryMapper.toDTO(inventory);
    }

    /**
     * Deletes an inventory record.
     *
     * @param id The inventory ID.
     * @return True if successfully deleted, false otherwise.
     * @throws InventoryNotFoundException If no inventory with the given ID exists.
     */
    @Transactional
    @Override
    public boolean deleteInventory(Long id) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new InventoryNotFoundException(id));

        boolean deleted = inventoryRepository.delete(id);
        if (deleted) {
            LOG.infof("Inventory deleted with ID: %d", id);
        } else {
            LOG.errorf("Failed to delete inventory with ID: %d", id);
        }
        return deleted;
    }

    /**
     * Updates stock when an inventory update event is received.
     *
     * @param event The {@link InventoryUpdateDTO} event.
     * @throws ProductNotFoundException If the product does not exist in inventory.
     * @throws InsufficientStockException If there is not enough stock available.
     */
    @Transactional
    public void updateStock(@Observes InventoryUpdateDTO event) {
        LOG.infof("Received Inventory Update Event: Product ID %d, Quantity %d", event.productId, event.quantity);

        Inventory inventory = inventoryRepository.findByProductId(event.productId)
                .orElseThrow(() -> new ProductNotFoundException(event.productId));

        if (inventory.getQuantity() < event.quantity) {
            throw new InsufficientStockException(event.productId);
        }

        inventory.setQuantity(inventory.getQuantity() - event.quantity);
        inventoryRepository.save(inventory);

        LOG.infof("Stock updated: Product ID %d, New Quantity %d", event.productId, inventory.getQuantity());
    }
}