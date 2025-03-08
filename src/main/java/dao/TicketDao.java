package dao;

import java.util.List;

import domain.Ticket;
import jpa.EntityManagerHelper;
import jakarta.persistence.EntityManager;

public class TicketDao {

    /**
     * Retourne tous les tickets.
     */
    public List<Ticket> getAllTickets() {
        return EntityManagerHelper.getEntityManager()
                .createQuery("SELECT t FROM Ticket t", Ticket.class)
                .getResultList();
    }

    /**
     * Récupère un ticket par son ID.
     */
    public Ticket getTicketById(Long id) {
        return EntityManagerHelper.getEntityManager().find(Ticket.class, id);
    }

    /**
     * Sauvegarde un nouveau ticket en base.
     */
    public void saveTicket(Ticket ticket) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        em.persist(ticket);
        EntityManagerHelper.commit();
    }

    /**
     * Supprime un ticket par ID.
     */
    public void deleteTicket(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        Ticket ticket = em.find(Ticket.class, id);
        if (ticket != null) {
            em.remove(ticket);
        }
        EntityManagerHelper.commit();
    }
}
