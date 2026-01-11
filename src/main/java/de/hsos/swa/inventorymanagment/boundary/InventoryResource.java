package de.hsos.swa.inventorymanagment.boundary;

import de.hsos.swa.inventorymanagment.control.InventoryService;
import de.hsos.swa.inventorymanagment.boundary.dtos.InventoryDTO;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * REST API resource for managing inventory.
 * <p>
 * This resource provides endpoints for CRUD operations on inventory items, including:
 * <ul>
 *     <li>Retrieving all inventory records</li>
 *     <li>Retrieving a specific inventory record by ID</li>
 *     <li>Creating a new inventory record</li>
 *     <li>Updating an existing inventory record</li>
 *     <li>Deleting an inventory record</li>
 * </ul>
 * <p>
 * Access is restricted based on roles:
 * <ul>
 *     <li>{@code warehouse_worker} and {@code warehouse_manager} can view inventory records.</li>
 *     <li>Only {@code warehouse_manager} can modify or delete inventory records.</li>
 * </ul>
 * </p>
 *
 * @author Nabeel Elamaireh
 *
 */
@Path("/inventory")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InventoryResource {

    /**
     * The service handling business logic for inventory management.
     */
    @Inject
    InventoryService inventoryService;

    /**
     * Retrieves all inventory records.
     * <p>
     * This endpoint is accessible to users with roles {@code warehouse_worker} and {@code warehouse_manager}.
     * </p>
     *
     * @return a list of all inventory records as {@link InventoryDTO} objects
     */
    @GET
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public List<InventoryDTO> getAllInventory() {
        return inventoryService.getAllInventory();
    }

    /**
     * Retrieves an inventory record by its unique identifier.
     * <p>
     * If the inventory item does not exist, this method may return a {@code 404 Not Found} response.
     * </p>
     * This endpoint is accessible to users with roles {@code warehouse_worker} and {@code warehouse_manager}.
     *
     * @param id the ID of the inventory record
     * @return the corresponding {@link InventoryDTO}, or a 404 response if not found
     */
    @GET
    @Path("/{id}")
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public InventoryDTO getInventoryById(@PathParam("id") Long id) {
        return inventoryService.getInventoryById(id);
    }

    /**
     * Creates a new inventory record.
     * <p>
     * This endpoint is accessible to users with roles {@code warehouse_worker} and {@code warehouse_manager}.
     * </p>
     *
     * @param dto the {@link InventoryDTO} containing inventory details
     * @return a {@link Response} with status {@code 201 Created} and the newly created inventory record
     */
    @POST
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public Response createInventory(InventoryDTO dto) {
        InventoryDTO created = inventoryService.createInventory(dto);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    /**
     * Updates an existing inventory record.
     * <p>
     * If the inventory record does not exist, this method may return a {@code 404 Not Found} response.
     * </p>
     * This endpoint is accessible to users with roles {@code warehouse_worker} and {@code warehouse_manager}.
     *
     * @param id  the ID of the inventory record to update
     * @param dto the {@link InventoryDTO} containing updated inventory information
     * @return a {@link Response} with status {@code 200 OK} containing the updated inventory record
     */
    @PUT
    @Path("/{id}")
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public Response updateInventory(@PathParam("id") Long id, InventoryDTO dto) {
        InventoryDTO updated = inventoryService.updateInventory(id, dto);
        return Response.ok(updated).build();
    }

    /**
     * Deletes an inventory record by its unique identifier.
     * <p>
     * If the inventory record does not exist, this method may return a {@code 404 Not Found} response.
     * </p>
     * This endpoint is accessible to users with roles {@code warehouse_worker} and {@code warehouse_manager}.
     *
     * @param id the ID of the inventory record to delete
     * @return a {@link Response} with status {@code 204 No Content} if deletion is successful
     */
    @DELETE
    @Path("/{id}")
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public Response deleteInventory(@PathParam("id") Long id) {
        inventoryService.deleteInventory(id);
        return Response.noContent().build();
    }
}
