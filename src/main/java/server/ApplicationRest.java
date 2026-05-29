package server;

import java.util.HashSet;
import java.util.Set;

import filter.CorsFilter;
import io.swagger.v3.jaxrs2.integration.resources.OpenApiResource;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import resources.ArtistResource;
import resources.AuthResource;
import resources.EventResource;
import resources.SwaggerResource;
import resources.TicketResource;
import resources.UserResource;

@ApplicationPath("/")
/**
 * ApplicationRest class
 */
public class ApplicationRest extends Application{
    
    @Override
    public Set<Class<?>> getClasses() {

        final Set<Class<?>> resources = new HashSet<Class<?>>();
        resources.add(UserResource.class);
        resources.add(ArtistResource.class);
        resources.add(EventResource.class);
        resources.add(TicketResource.class);
        resources.add(AuthResource.class);
        
        resources.add(CorsFilter.class);
        resources.add(OpenApiResource.class);
        resources.add(SwaggerResource.class);
        
        return resources;
    }
}
