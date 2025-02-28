package ressources;

import java.util.List;

import dao.UserDao;
import domain.User;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

@Path("/users")
/**
 * UserRessource class
 */
@Produces("application/json")
public class UserRessource {

    UserDao userDao = new UserDao();

    @GET
    public List<User> getUsers() {
        return userDao.getAllUsers();
    }
    
}
