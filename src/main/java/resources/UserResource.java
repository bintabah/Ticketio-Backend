package resources;

import java.util.List;
import java.util.stream.Collectors;

import dao.UserDao;
import dto.UserDto;
import domain.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/users")
/**
 * UserResource class
 */
@Produces("application/json")
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Users", description = "API to manage users")
public class UserResource {
private UserDao userDao = new UserDao();

    @GET
    @Operation(summary = "Get all users", description = "Returns the list of users")
    @ApiResponse(responseCode = "200", description = "Success")
    public List<UserDto> getUsers() {
        return userDao.getAllUsers()
                      .stream()
                      .map(UserDto::new) // Transformation User -> UserDto
                      .collect(Collectors.toList());
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get a user by ID", description = "Returns a specific user")
    @ApiResponse(responseCode = "200", description = "User found")
    @ApiResponse(responseCode = "404", description = "User not found")
    public Response getUserById(@PathParam("id") Long id) {
        User user = userDao.getUserById(id);
        if (user == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(new UserDto(user)).build();
    }

    @POST
    @Operation(summary = "Create a new user", description = "Add a new user to the database")
    @ApiResponse(responseCode = "201", description = "User created")
    public Response createUser(User user) {
        userDao.saveUser(user);
        return Response.status(Response.Status.CREATED).entity(new UserDto(user)).build();
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete a user", description = "Delete a user from the database")
    @ApiResponse(responseCode = "204", description = "User deleted")
    public Response deleteUser(@PathParam("id") Long id) {
        userDao.deleteUser(id);
        return Response.status(Response.Status.NO_CONTENT).build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update a user", description = "Update a user")
    @ApiResponse(responseCode = "200", description = "User updated")
    public Response updateUser(@PathParam("id") Long id, User user) {
        try {
            user.setUserId(id);
            userDao.partialUpdateUser(user);
            User updatedUser = userDao.getUserById(id);
            if (updatedUser == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            return Response.ok(new UserDto(updatedUser)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
        }
    }
}
