package de.hsos.swa.web.view;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import java.net.URI;

/**
 * Redirect resource for handling root path navigation.
 * <p>
 * This resource automatically redirects users who access the root URL ({@code /})
 * to the login page at {@code /login}.
 * </p>
 *
 * <p><b>Functionality:</b></p>
 * <ul>
 *     <li>Handles GET requests to {@code /}.</li>
 *     <li>Redirects users to the login page.</li>
 *     <li>Can be extended to redirect users based on authentication status.</li>
 * </ul>
 *
 * <p>This class ensures that the application has a defined entry point when users access
 * the root URL.</p>
 *
 * @author Nabeel Elamaireh
 */
@Path("/")
public class RedirectResource {

    /**
     * Handles GET requests to the root URL and redirects users to the login page.
     * <p>
     * If needed, this method can be modified to redirect authenticated users
     * to a dashboard or another appropriate page.
     * </p>
     *
     * @return a {@link Response} object that redirects to {@code /login}
     */
    @GET
    public Response redirectToLogin() {
        return Response.seeOther(URI.create("/login")).build();
    }
}
