package de.hsos.swa.inventorymanagment.boundary.view;

import de.hsos.swa.inventorymanagment.control.ProductService;
import de.hsos.swa.inventorymanagment.boundary.dtos.ProductDTO;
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
 * REST resource for managing products via a web-based interface.
 * <p>
 * This resource handles CRUD operations for products and integrates with Qute templates
 * to render HTML pages.
 * </p>
 *
 * <p>
 * All endpoints require the role {@code warehouse_manager} for access control.
 * </p>
 *
 * @author Nabeel Elamaireh
 */
@Blocking
@Path("/web/products")
@Produces(MediaType.TEXT_HTML)
@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
public class ProductWebResource {

    /**
     * The service handling product-related business logic.
     */
    @Inject
    ProductService productService;

    /**
     * Template for rendering the product list view.
     */
    @Inject
    Template productList;

    /**
     * Template for rendering the product detail view.
     */
    @Inject
    Template productDetail;

    /**
     * Template for rendering the product creation/edit form.
     */
    @Inject
    Template productForm;

    /**
     * Retrieves all products or filters by a specific product ID.
     * <p>
     * If a {@code searchId} is provided, only the matching product is returned;
     * otherwise, all products are listed.
     * </p>
     *
     * @param searchId the optional ID to filter products
     * @return a Qute template instance containing the product list
     */
    @GET
    @RolesAllowed("warehouse_manager")
    public TemplateInstance getAllProducts(@QueryParam("searchId") Long searchId) {
        List<ProductDTO> products;
        if (searchId != null) {
            ProductDTO product = productService.getProductById(searchId);
            products = (product != null) ? List.of(product) : List.of();
        } else {
            products = productService.getAllProducts();
        }
        return productList.data("products", products);
    }

    /**
     * Retrieves a single product by ID and displays its details.
     *
     * @param id the ID of the product to retrieve
     * @return a Qute template instance containing the product details
     */
    @GET
    @Path("/{id}")
    @RolesAllowed("warehouse_manager")
    public TemplateInstance getProductById(@PathParam("id") Long id) {
        ProductDTO product = productService.getProductById(id);
        return productDetail.data("product", product);
    }

    /**
     * Displays the product creation form.
     *
     * @return a Qute template instance for the product creation form
     */
    @GET
    @Path("/new")
    @RolesAllowed("warehouse_manager")
    public TemplateInstance createProductForm() {
        return productForm.data("action", "create")
                .data("product", new ProductDTO());
    }

    /**
     * Creates a new product and redirects to its detail page.
     * <p>
     * If successful, redirects to {@code /web/products/{id}}.
     * </p>
     *
     * @param name        the name of the product
     * @param description the description of the product
     * @return a redirect response to the created product's detail page
     */
    @POST
    @Path("/new")
    @RolesAllowed("warehouse_manager")
    public Response createProduct(@FormParam("name") String name,
                                  @FormParam("description") String description) {
        ProductDTO dto = new ProductDTO(null, name, description);
        ProductDTO created = productService.createProduct(dto);
        return Response.seeOther(URI.create("/web/products/" + created.getId())).build();
    }

    /**
     * Displays the product edit form for a given product ID.
     *
     * @param id the ID of the product to edit
     * @return a Qute template instance for the product edit form
     */
    @GET
    @Path("/{id}/edit")
    @RolesAllowed("warehouse_manager")
    public TemplateInstance updateProductForm(@PathParam("id") Long id) {
        ProductDTO product = productService.getProductById(id);
        return productForm.data("action", "update")
                .data("product", product);
    }

    /**
     * Updates an existing product and redirects to its detail page.
     * <p>
     * If successful, redirects to {@code /web/products/{id}}.
     * </p>
     *
     * @param id          the ID of the product to update
     * @param name        the updated name of the product
     * @param description the updated description of the product
     * @return a redirect response to the updated product's detail page
     */
    @POST
    @Path("/{id}/edit")
    @RolesAllowed("warehouse_manager")
    public Response updateProduct(@PathParam("id") Long id,
                                  @FormParam("name") String name,
                                  @FormParam("description") String description) {
        ProductDTO dto = new ProductDTO(id, name, description);
        ProductDTO updated = productService.updateProduct(id, dto);
        return Response.seeOther(URI.create("/web/products/" + updated.getId())).build();
    }

    /**
     * Deletes a product and redirects back to the product list page.
     *
     * @param id the ID of the product to delete
     * @return a redirect response to the product list
     */
    @POST
    @Path("/{id}/delete")
    @RolesAllowed("warehouse_manager")
    public Response deleteProduct(@PathParam("id") Long id) {
        productService.deleteProduct(id);
        return Response.seeOther(URI.create("/web/products")).build();
    }
}
