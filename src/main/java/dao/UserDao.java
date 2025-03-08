package dao;

import java.util.List;

import domain.User;
import jakarta.persistence.EntityManager;
import jpa.EntityManagerHelper;

/**
 * UserDao class
 */
public class UserDao {
    
    /**
     * Return a list of users
     */
    public List<User> getAllUsers() {
        return EntityManagerHelper.getEntityManager().createQuery("Select u From User u", User.class).getResultList();
    }
    
    /**
     * Get a user by its ID
     * @param id
     * @return Return the user
     */
    public User getUserById(Long id) {
        return EntityManagerHelper.getEntityManager().find(User.class, id);
    }

    /**
     * Save a new user in the database
     */
    public void saveUser(User user) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        em.persist(user);
        EntityManagerHelper.commit();
    }

    /**
     * Delete a user by its ID
     */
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
