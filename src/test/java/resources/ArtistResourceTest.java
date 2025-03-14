package resources;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import dao.ArtistDao;
import dao.GenericDao;
import domain.Artist;
import domain.Event;
import dto.ArtistDto;
import jakarta.ws.rs.core.Response;
import jpa.EntityManagerHelper;

public class ArtistResourceTest {
    private static ArtistDao artistDao;
    private static GenericDao genericDao;
    private static ArtistResource artistResource;
    
    @BeforeAll
    public static void setUp() {
        genericDao = new GenericDao();

        try {
                EntityManagerHelper.rollback();
            } catch (Exception e) {
                // Ignore - just making sure we're clean
            }
        genericDao.deleteAllData();

        artistDao = new ArtistDao();
        artistResource = new ArtistResource();
    }

    @Test
    public void testGetArtistById() {
        // Create test artist
        Artist artist = new Artist();
        artist.setName("Test Artist");
        artist.setGenre("Rock");
        artistDao.saveArtist(artist);

        Long generatedId = artist.getArtistId();
        assertNotNull(generatedId, "Artist ID should be generated");

        // Test the endpoint
        Response response = artistResource.getArtistById(generatedId);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        ArtistDto artistDto = (ArtistDto) response.getEntity();
        assertEquals(generatedId, artistDto.getArtistId());
        assertEquals(artist.getName(), artistDto.getName());
        assertEquals(artist.getGenre(), artistDto.getGenre());
    }

    @Test
    public void testGetArtistByIdNotFound() {
        Response response = artistResource.getArtistById(999L);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
    }

    @Test
    public void testGetAllArtists() {
        Artist artist1 = new Artist();
        artist1.setName("Test Artist 1");
        artist1.setGenre("Rock");
        artistDao.saveArtist(artist1);
        Long generatedId1 = artist1.getArtistId();
        assertNotNull(generatedId1, "Artist ID should be generated");

        Artist artist2 = new Artist();
        artist2.setName("Test Artist 2");
        artist2.setGenre("Pop");
        artistDao.saveArtist(artist2);
        Long generatedId2 = artist2.getArtistId();
        assertNotNull(generatedId2, "Artist ID should be generated");

        List<ArtistDto> artistDtos = artistResource.getAllArtists();

        assertEquals(2, artistDtos.size());
        
        assertEquals(artist1.getArtistId(), artistDtos.get(0).getArtistId());
        assertEquals(artist1.getName(), artistDtos.get(0).getName());
        assertEquals(artist1.getGenre(), artistDtos.get(0).getGenre());
        
        assertEquals(artist2.getArtistId(), artistDtos.get(1).getArtistId());
        assertEquals(artist2.getName(), artistDtos.get(1).getName());
        assertEquals(artist2.getGenre(), artistDtos.get(1).getGenre());
    }

    @Test
    public void testCreateArtist() {
        // Create a new artist
        Artist artist = new Artist();
        artist.setName("New Artist");
        artist.setGenre("Jazz");

        // Test the endpoint
        Response response = artistResource.createArtist(artist);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
        ArtistDto artistDto = (ArtistDto) response.getEntity();
        assertNotNull(artistDto.getArtistId());
        assertEquals(artist.getName(), artistDto.getName());
        assertEquals(artist.getGenre(), artistDto.getGenre());
    }

    @Test
    public void testUpdateArtist() {
        // Create initial artist
        Artist artist = new Artist();
        artist.setArtistId(1L);
        artist.setName("Initial Artist");
        artist.setGenre("Rock");
        artistDao.saveArtist(artist);

        // Create updated artist data
        Artist updatedArtist = new Artist();
        updatedArtist.setName("Updated Artist");
        updatedArtist.setGenre("Alternative Rock");

        // Test the endpoint
        Response response = artistResource.updateArtist(1L, updatedArtist);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        ArtistDto artistDto = (ArtistDto) response.getEntity();
        assertEquals(artist.getArtistId(), artistDto.getArtistId());
        assertEquals(updatedArtist.getName(), artistDto.getName());
        assertEquals(updatedArtist.getGenre(), artistDto.getGenre());
    }

    @Test
    public void testPartialUpdateArtist() {
        // Create initial artist
        Artist artist = new Artist();
        artist.setArtistId(1L);
        artist.setName("Initial Artist");
        artist.setGenre("Rock");
        artistDao.saveArtist(artist);

        // Create partial update with only name field
        Artist partialUpdate = new Artist();
        partialUpdate.setName("Partially Updated Artist");

        // Test the endpoint
        Response response = artistResource.partialUpdateArtist(1L, partialUpdate);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        ArtistDto artistDto = (ArtistDto) response.getEntity();
        assertEquals(artist.getArtistId(), artistDto.getArtistId());
        assertEquals(partialUpdate.getName(), artistDto.getName());
        // Genre should remain unchanged
        assertEquals(artist.getGenre(), artistDto.getGenre());
    }

    @Test
    public void testDeleteArtist() {
        // Create test artist
        Artist artist = new Artist();
        artist.setArtistId(1L);
        artist.setName("Artist to Delete");
        artist.setGenre("Blues");
        artistDao.saveArtist(artist);

        // Test the endpoint
        Response response = artistResource.deleteArtist(1L);

        assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus());
        assertNull(artistDao.getArtistById(1L));
    }
    
    @Test
    public void testArtistWithEvents() {
        // Create artist with events
        Artist artist = new Artist();
        artist.setArtistId(1L);
        artist.setName("Artist with Events");
        artist.setGenre("Electronic");
        
        List<Event> events = new ArrayList<>();
        Event event = new Event();
        event.setEventId(101L);
        event.setLabel("Concert for Artist");
        event.setArtist(artist);
        events.add(event);
        
        artist.setEvents(events);
        artistDao.saveArtist(artist);
        
        // Test the endpoint
        Response response = artistResource.getArtistById(1L);
        
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        ArtistDto artistDto = (ArtistDto) response.getEntity();
    }

    @AfterAll
    public static void cleanUp() {
        genericDao.deleteAllData();
    }
}