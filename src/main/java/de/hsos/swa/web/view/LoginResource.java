package de.hsos.swa.web.view;

import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.Collections;

/**
 * Web-based login resource.
 * <p>
 * This resource provides an HTML-based login page for users.
 * The login template is rendered using Quarkus Qute.
 * </p>
 *
 * <p><b>Functionality:</b></p>
 * <ul>
 *     <li>Serves an HTML login page at {@code /login}.</li>
 *     <li>Uses a Qute template to render the login form dynamically.</li>
 *     <li>Can be extended to display authentication errors or messages.</li>
 * </ul>
 *
 * <p>This resource does not handle authentication logic directly but provides the UI.</p>
 *
 * @author Nabeel Elamaireh
 */
@Path("/login")
public class LoginResource {

    /**
     * Injected Qute template for rendering the login page.
     */
    @Inject
    Template login;

    /**
     * Handles the GET request to display the login page.
     * <p>
     * This method returns a Qute template instance that renders an HTML login form.
     * Additional data (e.g., error messages) can be added to the template if needed.
     * </p>
     *
     * @return a rendered HTML login page
     */
    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance showLogin() {
        return login.data(Collections.emptyMap());
    }
}
