package dao;

import jakarta.persistence.EntityManager;
import jpa.EntityManagerHelper;

public class GenericDao {

    /**
     * Delete all data from the database
     */
    public void deleteAllData() {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        em.createQuery("DELETE FROM Ticket").executeUpdate();
        em.createQuery("DELETE FROM Event").executeUpdate();
        em.createQuery("DELETE FROM Artist").executeUpdate();
        em.createQuery("DELETE FROM User").executeUpdate();
        EntityManagerHelper.commit();
    }
}