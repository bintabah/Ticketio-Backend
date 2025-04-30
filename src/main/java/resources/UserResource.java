package resources;

import java.util.List;
import java.util.stream.Collectors;

import dao.UserDao;
import dto.UserDto;
import domain.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/users")
/**
 * UserResource class
 */
@Produces(MediaType.APPLICATION_JSON)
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
                      .map(UserDto::new)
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
            return Response.status(Response.Status.NOT_FOUND)
                         .entity("User with ID " + id + " not found")
                         .build();
        }
        return Response.ok(new UserDto(user)).build();
    }

    @POST
    @Operation(summary = "Create a new user", description = "Add a new user to the database")
    @ApiResponse(responseCode = "201", description = "User created")
    @ApiResponse(responseCode = "400", description = "Invalid input")
    @ApiResponse(responseCode = "500", description = "Server error")
    public Response createUser(User user) {
        try {
            if (user == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                             .entity("Invalid input: User must not be null")
                             .build();
            }
            userDao.saveUser(user);
            return Response.status(Response.Status.CREATED)
                         .entity(new UserDto(user))
                         .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                         .entity("Error creating user: " + e.getMessage())
                         .build();
        }
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update a user", description = "Update a user")
    @ApiResponse(responseCode = "200", description = "User updated")
    @ApiResponse(responseCode = "404", description = "User not found")
    @ApiResponse(responseCode = "400", description = "Invalid input")
    @ApiResponse(responseCode = "500", description = "Server error")
    public Response updateUser(@PathParam("id") Long id, User user) {
        try {
            if (id == null || user == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                             .entity("Invalid input: ID and user must not be null")
                             .build();
            }

            user.setUserId(id);
            User updatedUser = userDao.updateUser(user);
            if (updatedUser == null) {
                return Response.status(Response.Status.NOT_FOUND)
                             .entity("User with ID " + id + " not found")
                             .build();
            }
            return Response.ok(new UserDto(updatedUser)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                         .entity("Error updating user: " + e.getMessage())
                         .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete a user", description = "Delete a user from the database")
    @ApiResponse(responseCode = "204", description = "User deleted")
    @ApiResponse(responseCode = "404", description = "User not found")
    @ApiResponse(responseCode = "500", description = "Server error")
    public Response deleteUser(@PathParam("id") Long id) {
        try {
            User user = userDao.getUserById(id);
            if (user == null) {
                return Response.status(Response.Status.NOT_FOUND)
                             .entity("User with ID " + id + " not found")
                             .build();
            }
            userDao.deleteUser(id);
            return Response.status(Response.Status.NO_CONTENT).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                         .entity("Error deleting user: " + e.getMessage())
                         .build();
        }
    }
}
