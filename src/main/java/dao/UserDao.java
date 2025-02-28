package dao;

import java.util.List;

import domain.User;
import jakarta.ws.rs.client.Entity;
import jpa.EntityManagerHelper;

public class UserDao {
    
    public List<User> getAllUsers() {
        
        return EntityManagerHelper.getEntityManager().createQuery("Select u From User u", User.class).getResultList();
    }
}
