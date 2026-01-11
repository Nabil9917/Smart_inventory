package de.hsos.swa.ordermanagment.boundary.view;

import de.hsos.swa.ordermanagment.boundary.dtos.OrderDTO;
import de.hsos.swa.ordermanagment.boundary.dtos.OrderItemDTO;
import de.hsos.swa.ordermanagment.control.OrderService;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import io.smallrye.common.annotation.Blocking;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Web-based resource for managing orders through an HTML interface.
 * <p>
 * This class provides endpoints for listing, creating, updating, and deleting orders.
 * It integrates with Quarkus Qute templates to generate dynamic HTML pages.
 * Access to all operations is restricted to users with the role {@code warehouse_manager}.
 * </p>
 *
 * <p><b>Endpoints:</b></p>
 * <ul>
 *     <li>GET /web/orders - Displays the list of orders.</li>
 *     <li>GET /web/orders/{id} - Shows order details.</li>
 *     <li>GET /web/orders/new - Displays the order creation form.</li>
 *     <li>POST /web/orders/new - Handles order creation.</li>
 *     <li>GET /web/orders/{id}/edit - Displays the order edit form.</li>
 *     <li>POST /web/orders/{id}/edit - Handles order updates.</li>
 *     <li>POST /web/orders/{id}/delete - Deletes an order.</li>
 * </ul>
 *
 * <p>All responses return HTML content rendered using Qute templates.</p>
 *
 * @author Nabeel Elamaireh
 */
@Blocking
@Path("/web/orders")
@Produces(MediaType.TEXT_HTML)
@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
@RolesAllowed("warehouse_manager")
public class OrderWebResource {

    /**
     * The service handling order-related business logic.
     */
    @Inject
    OrderService orderService;

    /**
     * Template for displaying the list of orders.
     */
    @Inject
    Template orderList;

    /**
     * Template for displaying order details.
     */
    @Inject
    Template orderDetail;

    /**
     * Template for creating or editing orders.
     */
    @Inject
    Template orderForm;

    /**
     * Retrieves all orders and displays them in an HTML list.
     *
     * @param searchId Optional search parameter to filter by order ID.
     * @return a rendered HTML page displaying orders.
     */
    @GET
    public TemplateInstance getOrders(@QueryParam("searchId") Long searchId) {
        List<OrderDTO> orders;
        if (searchId != null) {
            OrderDTO order = orderService.getOrderById(searchId);
            orders = (order != null) ? List.of(order) : List.of();
        } else {
            orders = orderService.getAllOrders();
        }
        return orderList.data("orders", orders);
    }

    /**
     * Retrieves a specific order by its ID and displays the details in an HTML view.
     *
     * @param id the order ID
     * @return a rendered HTML page showing the order details
     */
    @GET
    @Path("/{id}")
    public TemplateInstance getOrderById(@PathParam("id") Long id) {
        OrderDTO order = orderService.getOrderById(id);
        return orderDetail.data("order", order);
    }

    /**
     * Displays the HTML form for creating a new order.
     *
     * @return a rendered HTML form for order creation
     */
    @GET
    @Path("/new")
    public TemplateInstance createOrderForm() {
        OrderDTO emptyOrder = new OrderDTO();
        return orderForm.data("action", "create")
                .data("order", emptyOrder);
    }

    /**
     * Handles the submission of the order creation form.
     * <p>
     * Parses form parameters and creates a new order in the system.
     * </p>
     *
     * @param orderDateStr   the order date as a string
     * @param deliveryDateStr the delivery date as a string
     * @param status         the status of the order
     * @param productIds     list of product IDs
     * @param quantities     list of quantities for each product
     * @return a redirection to the order details page
     */
    @POST
    @Path("/new")
    public Response createOrder(@FormParam("orderDate") String orderDateStr,
                                @FormParam("deliveryDate") String deliveryDateStr,
                                @FormParam("status") String status,
                                @FormParam("productId") List<Long> productIds,
                                @FormParam("quantity") List<Integer> quantities) {
        LocalDate orderDate = LocalDate.parse(orderDateStr);
        LocalDate deliveryDate = LocalDate.parse(deliveryDateStr);

        List<OrderItemDTO> items = new ArrayList<>();
        for (int i = 0; i < productIds.size(); i++) {
            items.add(new OrderItemDTO(productIds.get(i), quantities.get(i)));
        }

        OrderDTO dto = new OrderDTO(null, orderDate, deliveryDate, status, items);
        OrderDTO created = orderService.createOrder(dto);
        return Response.seeOther(URI.create("/web/orders/" + created.getId())).build();
    }

    /**
     * Displays the HTML form for editing an existing order.
     *
     * @param id the order ID to edit
     * @return a rendered HTML form with the order's current details
     */
    @GET
    @Path("/{id}/edit")
    public TemplateInstance updateOrderForm(@PathParam("id") Long id) {
        OrderDTO order = orderService.getOrderById(id);
        return orderForm.data("action", "update")
                .data("order", order);
    }

    /**
     * Handles the submission of the order update form.
     * <p>
     * Parses form parameters and updates the specified order.
     * </p>
     *
     * @param id             the order ID to update
     * @param orderDateStr   the updated order date
     * @param deliveryDateStr the updated delivery date
     * @param status         the updated order status
     * @param productIds     updated product IDs
     * @param quantities     updated product quantities
     * @return a redirection to the updated order details page
     */
    @POST
    @Path("/{id}/edit")
    public Response updateOrder(@PathParam("id") Long id,
                                @FormParam("orderDate") String orderDateStr,
                                @FormParam("deliveryDate") String deliveryDateStr,
                                @FormParam("status") String status,
                                @FormParam("productId") List<Long> productIds,
                                @FormParam("quantity") List<Integer> quantities) {
        LocalDate orderDate = LocalDate.parse(orderDateStr);
        LocalDate deliveryDate = LocalDate.parse(deliveryDateStr);

        List<OrderItemDTO> items = new ArrayList<>();
        for (int i = 0; i < productIds.size(); i++) {
            items.add(new OrderItemDTO(productIds.get(i), quantities.get(i)));
        }

        OrderDTO dto = new OrderDTO(id, orderDate, deliveryDate, status, items);
        OrderDTO updated = orderService.updateOrder(id, dto);
        return Response.seeOther(URI.create("/web/orders/" + updated.getId())).build();
    }

    /**
     * Deletes an order by its ID and redirects to the order list page.
     *
     * @param id the ID of the order to delete
     * @return a redirection to the order list page
     */
    @POST
    @Path("/{id}/delete")
    public Response deleteOrder(@PathParam("id") Long id) {
        orderService.deleteOrder(id);
        return Response.seeOther(URI.create("/web/orders")).build();
    }
}
