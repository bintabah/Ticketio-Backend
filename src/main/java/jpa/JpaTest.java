package jpa;


import java.util.Date;

import domain.Artist;
import domain.Event;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class JpaTest {


	private EntityManager manager;

	public JpaTest(EntityManager manager) {
		this.manager = manager;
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

			Artist artist1 = new Artist("Hadja", "Zouk");
			Artist artist2 = new Artist("Koffi", "Coupé-décalé");

			manager.persist(artist1);
			manager.persist(artist2);

			Event event1 = new Event(null,"Concert de Hadja", new Date(), "Paris", 20.0, "Concert de Hadja à Paris", 1000, "En cours", 100);
			Event event2 = new Event(null,"Concert de Koffi", new Date(), "Paris", 20.0, "Concert de Koffi à Paris", 1000, "En cours", 100);

			event1.setArtist(artist1);
			event2.setArtist(artist1);

			manager.persist(event1);
			manager.persist(event2);
			// TODO create and persist entity
		} catch (Exception e) {
			e.printStackTrace();
		}
		tx.commit();

			
   	 manager.close();
		EntityManagerHelper.closeEntityManagerFactory();
		System.out.println(".. done");
	}




}
