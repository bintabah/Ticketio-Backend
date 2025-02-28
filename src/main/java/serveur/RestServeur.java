package serveur;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import org.glassfish.jersey.servlet.ServletContainer;

import java.util.logging.Logger;

public class RestServeur {

    public static void main(String[] args) throws Exception {
        int port = 8081;

        // Création du serveur Jetty
        Server server = new Server(port);

        // Configuration du contexte Servlet
        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");
        server.setHandler(context);

        // Enregistrement de Jersey (JAX-RS) comme servlet
        ServletHolder servletHolder = new ServletHolder(new ServletContainer());
        servletHolder.setInitParameter("jakarta.ws.rs.Application", "serveur.ApplicationRest");
        
        servletHolder.setInitParameter("jersey.config.server.provider.packages", "package.avec.tes.resources");
        context.addServlet(servletHolder, "/api/*");

        // Démarrer le serveur Jetty
        server.start();
        Logger.getLogger(RestServeur.class.getName()).info("✅ Server started on http://localhost:" + port + "/api");
        server.join();
    }
}
