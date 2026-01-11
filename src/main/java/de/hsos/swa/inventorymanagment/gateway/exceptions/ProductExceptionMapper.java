package de.hsos.swa.inventorymanagment.gateway.exceptions;

import de.hsos.swa.shared.exceptions.InsufficientStockException;
import de.hsos.swa.shared.exceptions.ProductNotFoundException;
import de.hsos.swa.shared.exceptions.InvalidInputException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.jboss.logging.Logger;

/**
 * Maps exceptions thrown in the product management system to appropriate HTTP responses.
 * This class handles exceptions globally and ensures that meaningful error messages
 * and status codes are returned to the client.
 *
 * @author Mohammed Al-ozair
 */
@Provider
public class ProductExceptionMapper implements ExceptionMapper<RuntimeException> {

    private static final Logger LOG = Logger.getLogger(ProductExceptionMapper.class);

    /**
     * Maps a runtime exception to an HTTP response.
     * This method checks the type of exception and returns an appropriate HTTP status code
     * and error message. It also logs the exception for debugging purposes.
     *
     * @param exception The exception to be mapped.
     * @return An HTTP response with the appropriate status code and error message.
     */
    @Override
    public Response toResponse(RuntimeException exception) {
        LOG.debug("Entered ProductExceptionMapper with exception: " + exception.getClass().getName());

        if (exception instanceof ProductNotFoundException) {
            LOG.errorf("Product not found: %s", exception.getMessage());
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(exception.getMessage())
                    .build();

        } else if (exception instanceof InvalidInputException) {
            LOG.errorf("Invalid input: %s", exception.getMessage());
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(exception.getMessage())
                    .build();

        } else if (exception instanceof InsufficientStockException) {
            LOG.errorf("Insufficient stock: %s", exception.getMessage());
            // Return 409 Conflict
            return Response.status(Response.Status.CONFLICT)
                    .entity(exception.getMessage())
                    .build();

        } else {
            LOG.errorf("Internal server error: %s", exception.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("An internal server error occurred.")
                    .build();
        }
    }
}