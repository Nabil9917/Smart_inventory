package de.hsos.swa.shared.exceptions;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

/**
 * Exception, die ausgelöst wird, wenn ein Produkt nicht gelöscht werden kann,
 * weil es noch in einem Lagerbestand (Inventory) existiert.
 *
 * @author Mohammed Al-ozair
 */
public class ProductInUseException extends WebApplicationException {
    /**
     * Erstellt eine neue `ProductInUseException`, die eine HTTP 409 (Conflict)-Antwort zurückgibt.
     *
     * @param productId Die ID des Produkts, das nicht gelöscht werden kann.
     */
    public ProductInUseException(Long productId) {
        super(Response.status(Response.Status.CONFLICT)
                .entity("{\"error\": \"Produkt mit ID " + productId + " kann nicht gelöscht werden, da es noch in einem Lagerbestand existiert.\"}")
                .build());
    }
}
