package resources;

import dao.UserDao;
import domain.User;
import dto.LoginRequestDto;
import dto.UserDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    private UserDao userDao = new UserDao();

    @POST
    @Path("/login")
    public Response login(LoginRequestDto loginRequest) {
        if (loginRequest == null || loginRequest.getEmail() == null || loginRequest.getPassword() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                         .entity("Email et mot de passe requis")
                         .build();
        }

        User user = userDao.findByEmail(loginRequest.getEmail());

        if (user == null || !user.getPassword().equals(loginRequest.getPassword())) {
            return Response.status(Response.Status.UNAUTHORIZED)
                         .entity("Email ou mot de passe incorrect")
                         .build();
        }

        return Response.ok(new UserDto(user)).build();
    }
}
