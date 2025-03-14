package dao;

import java.util.List;

import domain.Ticket;
import jpa.EntityManagerHelper;
import jakarta.persistence.EntityManager;

/**
 * TicketDao class
 */
public class TicketDao {
    /**
     * Return a list of tickets
     */
    public List<Ticket> getAllTickets() {
        return EntityManagerHelper.getEntityManager()
                .createQuery("SELECT t FROM Ticket t", Ticket.class)
                .getResultList();
    }

    /**
     * Get a ticket by its ID
     * @param id
     * @return Return the ticket
     */
    public Ticket getTicketById(Long id) {
        return EntityManagerHelper.getEntityManager().find(Ticket.class, id);
    }

    /**
     * Save a new ticket in the database
     */
    public void saveTicket(Ticket ticket) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        em.persist(ticket);
        EntityManagerHelper.commit();
    }

    /**
     * Delete a ticket by its ID
     */
    public void deleteTicket(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        Ticket ticket = em.find(Ticket.class, id);
        if (ticket != null) {
            em.remove(ticket);
        }
        EntityManagerHelper.commit();
    }

    /**
     * Update a ticket
     */
    public void updateTicket(Ticket ticket) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        em.merge(ticket);
        EntityManagerHelper.commit();
    }
}
