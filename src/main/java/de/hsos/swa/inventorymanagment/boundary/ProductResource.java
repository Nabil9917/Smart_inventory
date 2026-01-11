package de.hsos.swa.inventorymanagment.boundary;

import de.hsos.swa.inventorymanagment.control.ProductService;
import de.hsos.swa.inventorymanagment.boundary.dtos.ProductDTO;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * REST API resource for managing products.
 * <p>
 * This resource provides endpoints for CRUD operations on products, including:
 * <ul>
 *     <li>Retrieving all products</li>
 *     <li>Retrieving a specific product by ID</li>
 *     <li>Creating a new product</li>
 *     <li>Updating an existing product</li>
 *     <li>Deleting a product</li>
 * </ul>
 * <p>
 * Access is restricted based on roles:
 * <ul>
 *     <li>{@code warehouse_worker} and {@code warehouse_manager} can view products.</li>
 *     <li>Only {@code warehouse_manager} can create, update, or delete products.</li>
 * </ul>
 * </p>
 *
 * @author Mohammed Al-ozair
 */
@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    /**
     * The service handling business logic for product operations.
     */
    @Inject
    ProductService productService;

    /**
     * Retrieves a list of all available products.
     * <p>
     * Only users with roles {@code warehouse_worker} or {@code warehouse_manager} are allowed to access this endpoint.
     * </p>
     *
     * @return a list of all products as {@link ProductDTO} objects
     */
    @GET
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public List<ProductDTO> getAllProducts() {
        return productService.getAllProducts();
    }

    /**
     * Retrieves a product by its unique identifier.
     * <p>
     * If the product does not exist, this method may return {@code null} or throw an exception depending on the service implementation.
     * </p>
     * Only users with roles {@code warehouse_worker} or {@code warehouse_manager} are allowed to access this endpoint.
     *
     * @param id the ID of the product to retrieve
     * @return the corresponding {@link ProductDTO}, or a 404 response if not found
     */
    @GET
    @Path("/{id}")
    @RolesAllowed({"warehouse_worker", "warehouse_manager"})
    public ProductDTO getProductById(@PathParam("id") Long id) {
        return productService.getProductById(id);
    }

    /**
     * Creates a new product in the inventory.
     * <p>
     * This endpoint is restricted to users with the {@code warehouse_manager} role.
     * </p>
     *
     * @param dto the {@link ProductDTO} containing product details
     * @return a {@link Response} with status {@code 201 Created} and the newly created product
     */
    @POST
    @RolesAllowed("warehouse_manager")
    public Response createProduct(ProductDTO dto) {
        ProductDTO created = productService.createProduct(dto);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    /**
     * Updates an existing product with new details.
     * <p>
     * If the product does not exist, this method may return a {@code 404 Not Found} response.
     * This endpoint is restricted to users with the {@code warehouse_manager} role.
     * </p>
     *
     * @param id  the ID of the product to update
     * @param dto the {@link ProductDTO} containing updated product information
     * @return a {@link Response} with status {@code 200 OK} containing the updated product
     */
    @PUT
    @Path("/{id}")
    @RolesAllowed("warehouse_manager")
    public Response updateProduct(@PathParam("id") Long id, ProductDTO dto) {
        ProductDTO updated = productService.updateProduct(id, dto);
        return Response.ok(updated).build();
    }

    /**
     * Deletes a product by its unique identifier.
     * <p>
     * If the product does not exist, this method may return a {@code 404 Not Found} response.
     * This endpoint is restricted to users with the {@code warehouse_manager} role.
     * </p>
     *
     * @param id the ID of the product to delete
     * @return a {@link Response} with status {@code 204 No Content} if deletion is successful
     */
    @DELETE
    @Path("/{id}")
    @RolesAllowed("warehouse_manager")
    public Response deleteProduct(@PathParam("id") Long id) {
        productService.deleteProduct(id);
        return Response.noContent().build();
    }
}
