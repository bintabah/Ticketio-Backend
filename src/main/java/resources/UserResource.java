package resources;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import dao.UserDao;
import domain.User;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

@Path("/users")
/**
 * UserResource class
 */
@Produces("application/json")
public class UserResource {

    UserDao userDao = new UserDao();

    @GET
    @JsonIgnoreProperties("tickets")
    public List<User> getUsers() {
        return userDao.getAllUsers();
    }
    
}
