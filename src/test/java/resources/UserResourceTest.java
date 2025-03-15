package resources;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.ws.rs.core.Response;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.util.ArrayList;
import java.util.List;
import dao.GenericDao;
import dao.UserDao;
import domain.Ticket;
import domain.User;
import dto.UserDto;
import jpa.EntityManagerHelper;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class UserResourceTest {
    private UserResource userResource;
    private UserDao userDao;
    private GenericDao genericDao;

    @BeforeAll
    public void setUp() {
        genericDao = new GenericDao();

        try {
            EntityManagerHelper.rollback();
        } catch (Exception e) {
            e.printStackTrace();
        }
        genericDao.deleteAllData();

        userDao = new UserDao();
        userResource = new UserResource();
    }

    @Test
    public void testGetUserById() {
        User user = new User();
        user.setName("Test User");
        user.setFirstName("Test");
        user.setEmail("ha@gmail.com");
        user.setPassword("1234");
        userDao.saveUser(user);

        Long generatedId = user.getUserId();
        assertNotNull(generatedId, "User ID should be generated");

        User userById = userDao.getUserById(generatedId);
        assertNotNull(userById, "User should be found");
        assertEquals("Test User", userById.getName());
        assertEquals("Test", userById.getFirstName());
        assertEquals("ha@gmail.com", userById.getEmail());
        assertEquals("1234", userById.getPassword());
        assertNull(userById.getTickets(), "User should not have tickets");
    }

    @Test
    public void testGetAllUsers() {
        User user1 = new User();
        user1.setName("Test User 1");
        user1.setFirstName("Test 1");
        user1.setEmail("ha@gmail.com");
        user1.setPassword("1234");
        userDao.saveUser(user1);

        User user2 = new User();
        user2.setName("Test User 2");
        user2.setFirstName("Test 2");
        user2.setEmail("ha@gmail.com");
        user2.setPassword("1234");
        userDao.saveUser(user2);

        List<UserDto> users = userResource.getUsers();
        boolean user1Found = false;
        boolean user2Found = false;

        for(UserDto userDto : users) {
            if (userDto.getUserId().equals(user1.getUserId())) {
                user1Found = true;
                assertEquals(user1.getName(), userDto.getName());
                assertEquals(user1.getFirstName(), userDto.getFirstName());
                assertEquals(user1.getEmail(), userDto.getEmail());
            } else if (userDto.getUserId().equals(user2.getUserId())) {
                user2Found = true;
                assertEquals(user2.getName(), userDto.getName());
                assertEquals(user2.getFirstName(), userDto.getFirstName());
                assertEquals(user2.getEmail(), userDto.getEmail());
            }
        }

        assertTrue(user1Found, "First user should be found");
        assertTrue(user2Found, "Second user should be found");
    }

    @Test
    public void testCreateUser() {
        User user = new User();
        user.setName("Test User");
        user.setFirstName("Test");
        user.setEmail("ha@gmail.com");
        user.setPassword("1234");

        Response response = userResource.createUser(user);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
        UserDto userDto = (UserDto) response.getEntity();
        assertNotNull(userDto.getUserId());
        assertEquals(user.getName(), userDto.getName());
        assertEquals(user.getFirstName(), userDto.getFirstName());
        assertEquals(user.getEmail(), userDto.getEmail());
    }

    @Test
    public void testUpdateUser() {
        User user = new User();
        user.setName("Initial User");
        user.setFirstName("Initial");
        user.setEmail("ha@gmail.com");
        user.setPassword("1234");
        userDao.saveUser(user);

        User updatedUser = new User();
        updatedUser.setName("Updated User");
        updatedUser.setFirstName("Updated");
        updatedUser.setEmail("ha@gmail.com");
        updatedUser.setPassword("1234");
        updatedUser.setTickets(new ArrayList<>());

        Ticket ticket = new Ticket();
        updatedUser.getTickets().add(ticket);
        Response response = userResource.updateUser(user.getUserId(), updatedUser);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        UserDto userDto = (UserDto) response.getEntity();

        assertEquals(user.getUserId(), userDto.getUserId());

        assertEquals(updatedUser.getName(), userDto.getName());
        assertEquals(updatedUser.getFirstName(), userDto.getFirstName());
        assertEquals(updatedUser.getEmail(), userDto.getEmail());

        assertEquals(1, user.getTickets().size());
    }

    @Test
    public void testDeleteUser() {
        User user = new User();
        user.setName("Test User");
        user.setFirstName("Test");
        user.setEmail("ha@gmail.com");
        user.setPassword("1234");
        userDao.saveUser(user);

        Long generatedId = user.getUserId();
        assertNotNull(generatedId, "User ID should be generated");

        Response response = userResource.deleteUser(generatedId);
        assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus());
        assertNull(userDao.getUserById(generatedId));
    }

    @Test
    public void testPartialUpdateUser() {
        User user = new User();
        user.setName("Initial User");
        user.setFirstName("Initial");
        user.setEmail("ha@gmail.com");
        user.setPassword("1234");
        userDao.saveUser(user);

        Long generatedId = user.getUserId();
        assertNotNull(generatedId, "User ID should be generated");

        User partialUpdate = new User();
        partialUpdate.setName("Partially Updated User");
        Response response = userResource.partialUpdateUser(generatedId, partialUpdate);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        UserDto userDto = (UserDto) response.getEntity();
        assertEquals(generatedId, userDto.getUserId());
        assertEquals(partialUpdate.getName(), userDto.getName());
        assertEquals(user.getFirstName(), userDao.getUserById(generatedId).getFirstName());
    }

    @Test
    public void testGestUserByIdNotFound() {
        Response response = userResource.getUserById(999L);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
    }

    @AfterAll
    public static void cleanUp() {
        GenericDao finalGenericDao = new GenericDao();
        finalGenericDao.deleteAllData();
    }
}
