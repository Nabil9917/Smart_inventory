package de.hsos.swa.ordermanagment.boundary;

import de.hsos.swa.ordermanagment.control.OrderService;
import de.hsos.swa.ordermanagment.boundary.dtos.OrderDTO;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * REST API resource for managing orders.
 * <p>
 * This resource provides endpoints to create, retrieve, update, and delete orders.
 * Access to these endpoints is restricted to users with the role {@code warehouse_manager}.
 * </p>
 *
 * <p><b>Endpoints:</b></p>
 * <ul>
 *     <li>GET /orders - Retrieves all orders.</li>
 *     <li>GET /orders/{id} - Retrieves a specific order by ID.</li>
 *     <li>POST /orders - Creates a new order.</li>
 *     <li>PUT /orders/{id} - Updates an existing order.</li>
 *     <li>DELETE /orders/{id} - Deletes an order.</li>
 * </ul>
 *
 * <p>All endpoints return JSON responses.</p>
 *
 * @author Nabeel Elamaireh, Mohammed Al-ozair
 */
@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {

    /**
     * Service handling order business logic.
     */
    @Inject
    OrderService orderService;

    /**
     * Retrieves all orders.
     * <p>
     * This endpoint returns a list of all orders in the system.
     * </p>
     *
     * @return a list of {@link OrderDTO} representing all orders
     */
    @GET
    @RolesAllowed("warehouse_manager")
    public List<OrderDTO> getOrders() {
        return orderService.getAllOrders();
    }

    /**
     * Retrieves an order by its unique identifier.
     *
     * @param id the ID of the order
     * @return the {@link OrderDTO} corresponding to the given ID
     * @throws NotFoundException if the order is not found
     */
    @GET
    @Path("/{id}")
    @RolesAllowed("warehouse_manager")
    public OrderDTO getOrderById(@PathParam("id") Long id) {
        return orderService.getOrderById(id);
    }

    /**
     * Updates an existing order.
     * <p>
     * The request must contain a valid {@link OrderDTO} with updated order details.
     * </p>
     *
     * @param id  the ID of the order to update
     * @param dto the updated order data
     * @return a response containing the updated order
     * @throws NotFoundException if the order does not exist
     * @throws BadRequestException if the provided data is invalid
     */
    @PUT
    @Path("/{id}")
    @RolesAllowed("warehouse_manager")
    public Response updateOrder(@PathParam("id") Long id, OrderDTO dto) {
        OrderDTO updated = orderService.updateOrder(id, dto);
        return Response.ok(updated).build();
    }

    /**
     * Creates a new order.
     * <p>
     * The request body must contain a valid {@link OrderDTO} with at least one item.
     * </p>
     *
     * @param orderDTO the order data
     * @return a response containing the created order
     * @throws BadRequestException if the request data is invalid
     * @throws InternalServerErrorException if an unexpected error occurs
     */
    @POST
    @RolesAllowed("warehouse_manager")
    public Response createOrder(OrderDTO orderDTO) {
        try {
            OrderDTO createdOrder = orderService.createOrder(orderDTO);
            return Response.status(Response.Status.CREATED).entity(createdOrder).build();
        } catch (IllegalStateException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Unexpected error occurred.\"}")
                    .build();
        }
    }

    /**
     * Deletes an order by its ID.
     * <p>
     * If the order exists, it will be removed from the system.
     * </p>
     *
     * @param id the ID of the order to delete
     * @return a {@link Response} with status {@code 204 No Content} if successful
     * @throws NotFoundException if the order does not exist
     */
    @DELETE
    @Path("/{id}")
    @RolesAllowed("warehouse_manager")
    public Response deleteOrder(@PathParam("id") Long id) {
        orderService.deleteOrder(id);
        return Response.noContent().build();
    }
}
