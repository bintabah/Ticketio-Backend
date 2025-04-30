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
        EntityManager em = EntityManagerHelper.getEntityManager();
        try {
            return em.createQuery("Select t From Ticket t", Ticket.class)
                    .setHint("jakarta.persistence.cache.retrieveMode", "BYPASS")
                    .getResultList();
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    /**
     * Get a ticket by its ID
     * @param id
     * @return Return the ticket
     */
    public Ticket getTicketById(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        try {
            List<Ticket> results = em.createQuery("Select t From Ticket t where t.ticketId = :id", Ticket.class)
                    .setParameter("id", id)
                    .setHint("jakarta.persistence.cache.retrieveMode", "BYPASS")
                    .getResultList();
            return results.isEmpty() ? null : results.get(0);
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    /**
     * Save a new ticket in the database
     */
    public void saveTicket(Ticket ticket) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        try {
            em.persist(ticket);
            EntityManagerHelper.commit();
        } catch (Exception e) {
            EntityManagerHelper.rollback();
            throw e;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    /**
     * Delete a ticket by its ID
     */
    public void deleteTicket(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        try {
            Ticket ticket = em.find(Ticket.class, id);
            if (ticket != null) {
                em.remove(ticket);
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
     * Update a ticket
     */
    public Ticket updateTicket(Ticket ticket) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        
        try {
            Ticket existingTicket = em.find(Ticket.class, ticket.getTicketId());
            if (existingTicket == null) {
                EntityManagerHelper.rollback();
                return null;
            }

            // Update only non-null fields
            if (ticket.getEvent() != null) {
                existingTicket.setEvent(ticket.getEvent());
            }
            if (ticket.getUser() != null) {
                existingTicket.setUser(ticket.getUser());
            }
            if (ticket.getDatePurchased() != null) {
                existingTicket.setDatePurchased(ticket.getDatePurchased());
            }
            if (ticket.getNoplace() != null) {
                existingTicket.setNoplace(ticket.getNoplace());
            }
            if (ticket.getCode() != null) {
                existingTicket.setCode(ticket.getCode());
            }
            if (ticket.getStatus() != null) {
                existingTicket.setStatus(ticket.getStatus());
            }

            // Merge the changes and ensure they are written to database
            Ticket mergedTicket = em.merge(existingTicket);
            em.flush();
            EntityManagerHelper.commit();
            
            return mergedTicket;
        } catch (Exception e) {
            EntityManagerHelper.rollback();
            throw e;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }
}
