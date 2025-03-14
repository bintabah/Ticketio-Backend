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
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        em.persist(user);
        EntityManagerHelper.commit();
    }

    /**
     * Delete a user by its ID
     */
    public void deleteUser(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        User user = em.find(User.class, id);
        if (user != null) {
            em.remove(user);
        }
        EntityManagerHelper.commit();
    }

    /**
     * Update a user
     */
    public void updateUser(User user) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        em.merge(user);
        EntityManagerHelper.commit();
    }

    /**
     * Partially update a user
     */
    public void partialUpdateUser(User user) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        User userToUpdate = em.find(User.class, user.getUserId());
        if (userToUpdate != null) {
            if (user.getFirstName() != null) {
                userToUpdate.setFirstName(user.getFirstName());
            }
            if (user.getName() != null) {
                userToUpdate.setName(user.getName());
            }
            if (user.getEmail() != null) {
                userToUpdate.setEmail(user.getEmail());
            }
            if (user.getPassword() != null) {
                userToUpdate.setPassword(user.getPassword());
            }
            if (user.getRole() != null) {
                userToUpdate.setRole(user.getRole());
            }
        }
        EntityManagerHelper.commit();
    }
}
