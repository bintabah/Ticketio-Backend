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
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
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
@Tag(name = "Utilisateurs", description = "API pour gérer les utilisateurs")
public class UserResource {
private UserDao userDao = new UserDao();

    @GET
    @Operation(summary = "Récupérer tous les utilisateurs", description = "Retourne la liste des utilisateurs")
    @ApiResponse(responseCode = "200", description = "Succès")
    public List<UserDto> getUsers() {
        return userDao.getAllUsers()
                      .stream()
                      .map(UserDto::new) // Transformation User -> UserDto
                      .collect(Collectors.toList());
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Récupérer un utilisateur par ID", description = "Retourne un utilisateur spécifique")
    @ApiResponse(responseCode = "200", description = "Utilisateur trouvé")
    @ApiResponse(responseCode = "404", description = "Utilisateur non trouvé")
    public Response getUserById(@PathParam("id") Long id) {
        User user = userDao.getUserById(id);
        if (user == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(new UserDto(user)).build();
    }

    @POST
    @Operation(summary = "Créer un nouvel utilisateur", description = "Ajoute un nouvel utilisateur à la base de données")
    @ApiResponse(responseCode = "201", description = "Utilisateur créé")
    public Response createUser(User user) {
        userDao.saveUser(user);
        return Response.status(Response.Status.CREATED).entity(new UserDto(user)).build();
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Supprimer un utilisateur", description = "Supprime un utilisateur de la base de données")
    @ApiResponse(responseCode = "204", description = "Utilisateur supprimé")
    public Response deleteUser(@PathParam("id") Long id) {
        userDao.deleteUser(id);
        return Response.status(Response.Status.NO_CONTENT).build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Mettre à jour un utilisateur", description = "Met à jour un utilisateur")
    @ApiResponse(responseCode = "200", description = "Utilisateur mis à jour")
    public Response updateUser(@PathParam("id") Long id, User user) {
        user.setUserId(id);
        userDao.updateUser(user);
        return Response.status(Response.Status.OK).entity(new UserDto(user)).build();
    }

    @PATCH
    @Path("/{id}")
    @Operation(summary = "Mettre à jour partiellement un utilisateur", description = "Met à jour partiellement un utilisateur")
    @ApiResponse(responseCode = "200", description = "Utilisateur mis à jour")
    public Response partialUpdateUser(@PathParam("id") Long id, User user) {
        user.setUserId(id);
        userDao.partialUpdateUser(user);
        return Response.status(Response.Status.OK).entity(new UserDto(user)).build();
    }
}
