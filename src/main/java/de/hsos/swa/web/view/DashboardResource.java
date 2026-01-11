package de.hsos.swa.web.view;

import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import io.quarkus.security.identity.SecurityIdentity;
import io.smallrye.common.annotation.Blocking;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 * Web-based dashboard resource for warehouse workers and managers.
 * <p>
 * This resource provides an HTML-based dashboard interface for users
 * with roles {@code warehouse_manager} and {@code warehouse_worker}.
 * </p>
 *
 * <p><b>Functionality:</b></p>
 * <ul>
 *     <li>Displays different dashboard views based on the user's role.</li>
 *     <li>Warehouse managers ({@code warehouse_manager}) may see additional administrative controls.</li>
 *     <li>Warehouse workers ({@code warehouse_worker}) have access to operational functions.</li>
 * </ul>
 *
 * <p>Integration with Quarkus Qute allows rendering dynamic HTML templates.</p>
 *
 * @author Nabeel Elamaireh
 */
@Path("/web/dashboard")
@Blocking
@RolesAllowed({"warehouse_manager", "warehouse_worker"})
@Produces(MediaType.TEXT_HTML)
public class DashboardResource {

    /**
     * Injected Qute template for rendering the dashboard page.
     */
    @Inject
    Template dashboard;

    /**
     * Security identity to determine the roles of the authenticated user.
     */
    @Inject
    SecurityIdentity securityIdentity;

    /**
     * Handles the GET request for the dashboard page.
     * <p>
     * This method determines whether the authenticated user has the {@code warehouse_manager}
     * role and passes this information to the Qute template for rendering conditional elements.
     * </p>
     *
     * @return a rendered HTML dashboard page with role-based content
     */
    @GET
    public TemplateInstance getDashboard() {
        boolean isManager = securityIdentity.getRoles().contains("warehouse_manager");
        return dashboard.data("isManager", isManager);
    }
}
