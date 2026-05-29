package server;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import org.glassfish.jersey.servlet.ServletContainer;

import java.util.logging.Logger;

public class RestServer {

    public static void main(String[] args) throws Exception {
        String portEnv = System.getenv("PORT");
        int port = portEnv != null ? Integer.parseInt(portEnv) : 8081;

        Server server = new Server(port);
        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        server.setHandler(context);
        ServletHolder servletHolder = new ServletHolder(new ServletContainer());
        servletHolder.setInitParameter("jakarta.ws.rs.Application", "server.ApplicationRest");

        servletHolder.setInitParameter("jersey.config.server.provider.classnames", 
        "io.swagger.v3.jaxrs2.integration.resources.OpenApiResource");

        context.addServlet(servletHolder, "/*");
        server.start();
        Logger.getLogger(RestServer.class.getName()).info("Server started on http://0.0.0.0:" + port + "/api/");
        server.join();
    }
}
