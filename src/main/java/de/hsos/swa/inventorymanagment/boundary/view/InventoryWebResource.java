package de.hsos.swa.inventorymanagment.boundary.view;

import de.hsos.swa.inventorymanagment.boundary.dtos.InventoryDTO;
import de.hsos.swa.inventorymanagment.boundary.dtos.ProductDTO;
import de.hsos.swa.inventorymanagment.control.InventoryService;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import io.smallrye.common.annotation.Blocking;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.util.List;

/**
 * Web-based UI resource for managing inventory.
 * <p>
 * This resource provides endpoints for handling inventory via an HTML-based interface.
 * It supports CRUD operations such as listing, creating, updating, and deleting inventory records.
 * </p>
 * <p>
 * The endpoints are designed for use with Qute templates to render dynamic HTML pages.
 * </p>
 * <p>
 * Access is restricted based on roles:
 * <ul>
 *     <li>{@code warehouse_worker} and {@code warehouse_manager} can view inventory records.</li>
 *     <li>Only {@code warehouse_manager} can modify or delete inventory records.</li>
 * </ul>
 * </p>
 *
 * @author Nabeel Elamaireh
 */
@Blocking
@Path("/web/inventory")
@Produces(MediaType.TEXT_HTML)
@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
public class InventoryWebResource {

    /**
     * The service handling business logic for inventory management.
     */
    @Inject
    InventoryService inventoryService;

    /**
     * Template for rendering the inventory list view.
     */
    @Inject
    Template inventoryList;

    /**
     * Template for rendering the inventory detail view.
     */
    @Inject
    Template inventoryDetail;

    /**
     * Template for rendering the inventory form (create/update).
     */
    @Inject
    Template inventoryForm;

    /**
     * Retrieves all inventory records or filters by a specific inventory ID.
     * <p>
     * If a {@code searchId} is provided, only the matching inventory entry is returned;
     * otherwise, all inventory records are listed.
     * </p>
     *
     * @param searchId the optional ID to filter inventory records
     * @return a Qute template instance containing the inventory list
     */
    @GET
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public TemplateInstance getAllInventory(@QueryParam("searchId") Long searchId) {
        List<InventoryDTO> inventories;
        if (searchId != null) {
            InventoryDTO inventory = inventoryService.getInventoryById(searchId);
            inventories = (inventory != null) ? List.of(inventory) : List.of();
        } else {
            inventories = inventoryService.getAllInventory();
        }
        return inventoryList.data("inventories", inventories);
    }

    /**
     * Retrieves a single inventory record by its ID and displays its details.
     *
     * @param id the ID of the inventory record
     * @return a Qute template instance containing the inventory details
     */
    @GET
    @Path("/{id}")
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public TemplateInstance getInventoryById(@PathParam("id") Long id) {
        InventoryDTO inventory = inventoryService.getInventoryById(id);
        return inventoryDetail.data("inventory", inventory);
    }

    /**
     * Displays the inventory creation form.
     *
     * @return a Qute template instance for the inventory creation form
     */
    @GET
    @Path("/new")
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public TemplateInstance createInventoryForm() {
        InventoryDTO emptyInventory = new InventoryDTO();
        emptyInventory.setProduct(new ProductDTO());
        return inventoryForm.data("action", "create")
                .data("inventory", emptyInventory);
    }

    /**
     * Handles the creation of a new inventory record.
     * <p>
     * After successful creation, the user is redirected to the inventory details page.
     * </p>
     *
     * @param productId the ID of the associated product
     * @param quantity  the quantity in stock
     * @param minStock  the minimum required stock level
     * @param location  the storage location
     * @return a redirect response to the created inventory details page
     */
    @POST
    @Path("/new")
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public Response createInventory(@FormParam("productId") Long productId,
                                    @FormParam("quantity") int quantity,
                                    @FormParam("minStock") int minStock,
                                    @FormParam("location") int location) {
        ProductDTO product = new ProductDTO();
        product.setId(productId);
        InventoryDTO dto = new InventoryDTO(null, product, quantity, minStock, location);
        InventoryDTO created = inventoryService.createInventory(dto);
        return Response.seeOther(URI.create("/web/inventory/" + created.getId())).build();
    }

    /**
     * Displays the inventory edit form for a given inventory record.
     *
     * @param id the ID of the inventory record to edit
     * @return a Qute template instance for the inventory edit form
     */
    @GET
    @Path("/{id}/edit")
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public TemplateInstance updateInventoryForm(@PathParam("id") Long id) {
        InventoryDTO inventory = inventoryService.getInventoryById(id);
        return inventoryForm.data("action", "update")
                .data("inventory", inventory);
    }

    /**
     * Handles updating an existing inventory record.
     * <p>
     * After successful update, the user is redirected to the inventory details page.
     * </p>
     *
     * @param id        the ID of the inventory record to update
     * @param productId the ID of the associated product
     * @param quantity  the updated quantity in stock
     * @param minStock  the updated minimum required stock level
     * @param location  the updated storage location
     * @return a redirect response to the updated inventory details page
     */
    @POST
    @Path("/{id}/edit")
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public Response updateInventory(@PathParam("id") Long id,
                                    @FormParam("productId") Long productId,
                                    @FormParam("quantity") int quantity,
                                    @FormParam("minStock") int minStock,
                                    @FormParam("location") int location) {
        ProductDTO product = new ProductDTO();
        product.setId(productId);
        InventoryDTO dto = new InventoryDTO(id, product, quantity, minStock, location);
        InventoryDTO updated = inventoryService.updateInventory(id, dto);
        return Response.seeOther(URI.create("/web/inventory/" + updated.getId())).build();
    }

    /**
     * Handles deleting an inventory record and redirects back to the inventory list.
     *
     * @param id the ID of the inventory record to delete
     * @return a redirect response to the inventory list
     */
    @POST
    @Path("/{id}/delete")
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public Response deleteInventory(@PathParam("id") Long id) {
        inventoryService.deleteInventory(id);
        return Response.seeOther(URI.create("/web/inventory")).build();
    }
}
