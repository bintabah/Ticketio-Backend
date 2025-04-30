package jpa;

import java.util.Date;
import java.util.List;

import domain.Artist;
import domain.Event;
import domain.Ticket;
import domain.TicketLastMinute;
import domain.TicketPremium;
import domain.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;

/**
 * JpaTest class (including service to create entities)
 */
public class JpaTest {
	private EntityManager manager;

	/**
	 * @param manager
	 *                Define the entity manager
	 */
	public JpaTest(EntityManager manager) {
		this.manager = manager;
	}

	/**
	 * Create artist
	 */
	private void createArtist() {
		int numOfArtist = manager.createQuery("Select a From Artist a", Artist.class).getResultList().size();
		System.out.println(numOfArtist);
		if (numOfArtist == 0) {
			Artist artist1 = new Artist("Hadja", "Zouk");
			Artist artist2 = new Artist("Koffi", "Coupé-décalé");

			manager.persist(artist1);
			manager.persist(artist2);
		}
	}

	/**
	 * Create event
	 */
	private void createEvent() {
		int numOfEvent = manager.createQuery("Select e From Event e", Event.class).getResultList().size();
		if (numOfEvent == 0) {
			List<Artist> artists = manager.createQuery("Select a From Artist a", Artist.class).getResultList();

			Event event1 = new Event("Concert de Hadja", new Date(), "Paris", 20.0, "Concert de Hadja à Paris", 1000,
					"ACTIVE", 0);
			Event event2 = new Event("Concerto à la Diabate", new Date(), "Conakry", 50.0, "Concert de Koffi à Conakry", 5000,
					"ACTIVE", 0);

			for (Artist artist : artists) {
				if (artist.getName().equals("Hadja")) {
					event1.setArtist(artist);
				} else {
					event2.setArtist(artist);
				}
			}
			manager.persist(event1);
			manager.persist(event2);
		}
	}

	/**
	 * Create user
	 */
	private void createUser() {
		int numOfUser = manager.createQuery("Select u From User u", User.class).getResultList().size();
		if (numOfUser == 0) {
			User user1 = new User("Ali", "Traoré", "ali@example.com", "password123", "+225 01020304", "Client");
			User user2 = new User("Mariam", "Diallo", "mariam@example.com", "securepass", "+224 56789012", "Client");
			User user3 = new User("Admin", "Admin", "admin@admin.com", "admin", "+224 56789012", "admin");

			manager.persist(user1);
			manager.persist(user2);
			manager.persist(user3);
		}
	}

	/**
	 * Create ticket
	 */
	private void createTicket() {
		int numOfTicket = manager.createQuery("Select t From Ticket t", Ticket.class).getResultList().size();
		if (numOfTicket == 0) {
			List<User> users = manager.createQuery("Select u From User u", User.class).getResultList();
			List<Event> events = manager.createQuery("Select e From Event e", Event.class).getResultList();
			java.sql.Date datePurchased = new java.sql.Date(new Date().getTime());

			Ticket ticket1 = new Ticket("A1", "123456", "En cours", datePurchased);
			Ticket ticket2 = new Ticket("A2", "654321", "En cours", datePurchased);

			for (User user : users) {
				if (user.getName().equals("Ali")) {
					ticket1.setUser(user);
				} else {
					ticket2.setUser(user);
				}
			}

			for (Event event : events) {
				if (event.getLabel().equals("Concert de Hadja")) {
					ticket1.setEvent(event);
				} else {
					ticket2.setEvent(event);
				}
			}

			manager.persist(ticket1);
			manager.persist(ticket2);
		}
	}

	/**
	 * Create ticket premium and last minute
	 */
	private void createTicketPremiumAndLastMinute() {
		int numOfTicketPremium = manager.createQuery("Select t From TicketPremium t", Ticket.class).getResultList()
				.size();
		int numOfTicketLastMinute = manager.createQuery("Select t From TicketLastMinute t", Ticket.class)
				.getResultList().size();
		if (numOfTicketPremium == 0 && numOfTicketLastMinute == 0) {
			List<User> users = manager.createQuery("Select u From User u", User.class).getResultList();
			List<Event> events = manager.createQuery("Select e From Event e", Event.class).getResultList();
			java.sql.Date datePurchased = new java.sql.Date(new Date().getTime());

			Ticket ticket1 = new TicketPremium("A1", "123456", "En cours", datePurchased, "VIP123", 50.0);
			Ticket ticket2 = new TicketLastMinute("A2", "654321", "En cours", datePurchased, 10.0);

			for (User user : users) {
				if (user.getName().equals("Ali")) {
					ticket1.setUser(user);
				} else {
					ticket2.setUser(user);
				}
			}

			for (Event event : events) {
				if (event.getLabel().equals("Concert de Hadja")) {
					ticket1.setEvent(event);
				} else {
					ticket2.setEvent(event);
				}
			}

			manager.persist(ticket1);
			manager.persist(ticket2);
		}
	}

	/**
	 * List upcoming events
	 * 
	 * @return
	 */
	public List<Object[]> listUpcomingEvents() {
		return manager.createNamedQuery("Event.findUpcomingWithTicketCountAndArtists", Object[].class)
				.getResultList();
	}

	/**
	 * Find upcoming events with ticket count and artists
	 * 
	 * @param em
	 * @return
	 */
	public List<Object[]> findUpcomingWithTicketCountAndArtists(EntityManager em) {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<Object[]> cq = cb.createQuery(Object[].class);
		Root<Event> event = cq.from(Event.class);

		Join<Event, Ticket> tickets = event.join("tickets", JoinType.LEFT);
		Join<Event, Artist> artist = event.join("artist", JoinType.LEFT);

		cq.multiselect(
				event,
				cb.count(tickets),
				cb.function("GROUP_CONCAT", String.class, artist.get("name"))
		);

		cq.where(cb.greaterThanOrEqualTo(event.get("date"), cb.currentDate()));
		cq.groupBy(event.get("eventId"));
		cq.orderBy(cb.desc(event.get("popularity")));
		
		return em.createQuery(cq).getResultList();
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		EntityManager manager = EntityManagerHelper.getEntityManager();

		JpaTest test = new JpaTest(manager);

		EntityTransaction tx = manager.getTransaction();
		tx.begin();
		try {

			test.createArtist();
			test.createEvent();
			test.createUser();
			test.createTicket();
			test.createTicketPremiumAndLastMinute();
			//List<Object[]> events = test.listUpcomingEvents();
			List<Object[]> events = test.findUpcomingWithTicketCountAndArtists(manager);
			System.out.println("Upcoming events number: " + events.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
		tx.commit();

		manager.close();
		EntityManagerHelper.closeEntityManagerFactory();
		System.out.println(".. done");
	}
}