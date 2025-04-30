package dao;

import java.util.List;

import domain.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jpa.EntityManagerHelper;

/**
 * UserDao class
 */
public class UserDao {
    
    /**
     * Return a list of users
     */
    public List<User> getAllUsers() {
        EntityManager em = EntityManagerHelper.getEntityManager();
        try {
            return em.createQuery("Select u From User u", User.class)
                    .setHint("jakarta.persistence.cache.retrieveMode", "BYPASS")
                    .getResultList();
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }
    
    /**
     * Get a user by its ID
     * @param id
     * @return Return the user
     */
    public User getUserById(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        try {
            List<User> results = em.createQuery("Select u From User u left join fetch u.tickets where u.userId = :id", User.class)
                    .setParameter("id", id)
                    .setHint("jakarta.persistence.cache.retrieveMode", "BYPASS")
                    .getResultList();
            return results.isEmpty() ? null : results.get(0);
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    /**
     * Save a new user in the database
     */
    public void saveUser(User user) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        try {
            em.persist(user);
            EntityManagerHelper.commit();
        } catch (Exception e) {
            EntityManagerHelper.rollback();
            throw e;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    /**
     * Delete a user by its ID
     */
    public void deleteUser(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        try {
            User user = em.find(User.class, id);
            if (user != null) {
                em.remove(user);
            }
            EntityManagerHelper.commit();
        } catch (Exception e) {
            EntityManagerHelper.rollback();
            throw e;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    /**
     * Update a user
     */
    public User updateUser(User user) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        
        try {
            User existingUser = em.find(User.class, user.getUserId());
            if (existingUser == null) {
                EntityManagerHelper.rollback();
                return null;
            }

            // Update only non-null fields
            if (user.getFirstName() != null) {
                existingUser.setFirstName(user.getFirstName());
            }
            if (user.getName() != null) {
                existingUser.setName(user.getName());
            }
            if (user.getEmail() != null) {
                existingUser.setEmail(user.getEmail());
            }
            if (user.getPassword() != null) {
                existingUser.setPassword(user.getPassword());
            }
            if (user.getRole() != null) {
                existingUser.setRole(user.getRole());
            }

            // Merge the changes and ensure they are written to database
            User mergedUser = em.merge(existingUser);
            em.flush();
            EntityManagerHelper.commit();
            
            return mergedUser;
        } catch (Exception e) {
            EntityManagerHelper.rollback();
            throw e;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    public User findByEmail(String email) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        try {
            return em.createQuery(
                "SELECT u FROM User u WHERE u.email = :email", User.class)
                .setParameter("email", email)
                .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    
}
