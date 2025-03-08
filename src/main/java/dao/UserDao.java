package dao;

import java.util.List;

import domain.User;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.client.Entity;
import jpa.EntityManagerHelper;

public class UserDao {
    
    public List<User> getAllUsers() {
        
        return EntityManagerHelper.getEntityManager().createQuery("Select u From User u", User.class).getResultList();
    }
    
    public User getUserById(Long id) {
        return EntityManagerHelper.getEntityManager().find(User.class, id);
    }

    public void saveUser(User user) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        em.persist(user);
        EntityManagerHelper.commit();
    }

    public void deleteUser(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        User user = em.find(User.class, id);
        if (user != null) {
            em.remove(user);
        }
        EntityManagerHelper.commit();
    }
}
