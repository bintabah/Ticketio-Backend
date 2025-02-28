package serveur;

import java.util.HashSet;
import java.util.Set;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import ressources.UserRessource;

@ApplicationPath("/api")
/**
 * ApplicationRest class
 */
public class ApplicationRest extends Application{
    
    @Override
    public Set<Class<?>> getClasses() {

        final Set<Class<?>> resources = new HashSet<Class<?>>();
        resources.add(UserRessource.class);
        
        return resources;
    }
}
