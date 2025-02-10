package jpa;


import java.util.Date;

import domain.Artist;
import domain.Event;
import domain.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class JpaTest {


	private EntityManager manager;

	public JpaTest(EntityManager manager) {
		this.manager = manager;
	}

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
	 * @param args
	 */
	public static void main(String[] args) {
			EntityManager manager = EntityManagerHelper.getEntityManager();

		JpaTest test = new JpaTest(manager);

		EntityTransaction tx = manager.getTransaction();
		tx.begin();
		try {

			test.createArtist();
		} catch (Exception e) {
			e.printStackTrace();
		}
		tx.commit();

			
   	 manager.close();
		EntityManagerHelper.closeEntityManagerFactory();
		System.out.println(".. done");
	}




}
