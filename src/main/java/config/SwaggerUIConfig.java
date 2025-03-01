package config;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("/swagger")
public class SwaggerUIConfig {

    @GET
    public Response redirectToSwaggerUI() {
        return Response.status(Response.Status.FOUND)
                       .header("Location", "/swagger-ui/index.html")
                       .build();
    }
}
