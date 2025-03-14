package resources;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import dao.ArtistDao;
import dao.GenericDao;
import domain.Artist;
import domain.Event;
import dto.ArtistDto;
import jakarta.ws.rs.core.Response;
import jpa.EntityManagerHelper;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ArtistResourceTest {
    private ArtistDao artistDao;
    private GenericDao genericDao;
    private ArtistResource artistResource;
    
    @BeforeAll
    public void setUp() {
        genericDao = new GenericDao();

        try {
            EntityManagerHelper.rollback();
        } catch (Exception e) {
            e.printStackTrace();
        }
        genericDao.deleteAllData();

        artistDao = new ArtistDao();
        artistResource = new ArtistResource();
    }

    @Test
    public void testGetArtistById() {
        Artist artist = new Artist();
        artist.setName("Test Artist");
        artist.setGenre("Rock");
        artistDao.saveArtist(artist);

        Long generatedId = artist.getArtistId();
        assertNotNull(generatedId, "Artist ID should be generated");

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
        genericDao.deleteAllData();
        
        Artist artist1 = new Artist();
        artist1.setName("Test Artist 1");
        artist1.setGenre("Rock");
        artistDao.saveArtist(artist1);
        Long id1 = artist1.getArtistId();
        
        Artist artist2 = new Artist();
        artist2.setName("Test Artist 2");
        artist2.setGenre("Pop");
        artistDao.saveArtist(artist2);
        Long id2 = artist2.getArtistId();

        List<ArtistDto> artistDtos = artistResource.getAllArtists();

        boolean foundArtist1 = false;
        boolean foundArtist2 = false;
        
        for (ArtistDto dto : artistDtos) {
            if (dto.getArtistId().equals(id1)) {
                foundArtist1 = true;
                assertEquals("Test Artist 1", dto.getName());
                assertEquals("Rock", dto.getGenre());
            }
            if (dto.getArtistId().equals(id2)) {
                foundArtist2 = true;
                assertEquals("Test Artist 2", dto.getName());
                assertEquals("Pop", dto.getGenre());
            }
        }
        
        assertTrue(foundArtist1, "First artist should be found");
        assertTrue(foundArtist2, "Second artist should be found");
    }

    @Test
    public void testCreateArtist() {
        Artist artist = new Artist();
        artist.setName("New Artist");
        artist.setGenre("Jazz");

        Response response = artistResource.createArtist(artist);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
        ArtistDto artistDto = (ArtistDto) response.getEntity();
        assertNotNull(artistDto.getArtistId());
        assertEquals(artist.getName(), artistDto.getName());
        assertEquals(artist.getGenre(), artistDto.getGenre());
    }

    @Test
    public void testUpdateArtist() {
        Artist artist = new Artist();
        artist.setName("Initial Artist");
        artist.setGenre("Rock");
        artistDao.saveArtist(artist);
        
        Long generatedId = artist.getArtistId();
        assertNotNull(generatedId, "Artist ID should be generated");

        Artist updatedArtist = new Artist();
        updatedArtist.setName("Updated Artist");
        updatedArtist.setGenre("Alternative Rock");

        Response response = artistResource.updateArtist(generatedId, updatedArtist);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        ArtistDto artistDto = (ArtistDto) response.getEntity();
        assertEquals(generatedId, artistDto.getArtistId());
        assertEquals(updatedArtist.getName(), artistDto.getName());
        assertEquals(updatedArtist.getGenre(), artistDto.getGenre());
    }

    @Test
    public void testPartialUpdateArtist() {
        Artist artist = new Artist();
        artist.setName("Initial Artist");
        artist.setGenre("Rock");
        artistDao.saveArtist(artist);
        
        Long generatedId = artist.getArtistId();
        assertNotNull(generatedId, "Artist ID should be generated");

        Artist partialUpdate = new Artist();
        partialUpdate.setName("Partially Updated Artist");

        Response response = artistResource.partialUpdateArtist(generatedId, partialUpdate);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        ArtistDto artistDto = (ArtistDto) response.getEntity();
        assertEquals(generatedId, artistDto.getArtistId());
        assertEquals(partialUpdate.getName(), artistDto.getName());
        assertEquals(artist.getGenre(), artistDao.getArtistById(generatedId).getGenre());
    }

    @Test
    public void testDeleteArtist() {
        Artist artist = new Artist();
        artist.setName("Artist to Delete");
        artist.setGenre("Blues");
        artistDao.saveArtist(artist);
        
        Long generatedId = artist.getArtistId();
        assertNotNull(generatedId, "Artist ID should be generated");

        Response response = artistResource.deleteArtist(generatedId);

        assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus());
        assertNull(artistDao.getArtistById(generatedId));
    }
    
    @Test
    public void testArtistWithEvents() {
        Artist artist = new Artist();
        artist.setName("Artist with Events");
        artist.setGenre("Electronic");
        
        artistDao.saveArtist(artist);
        Long artistId = artist.getArtistId();
        
        List<Event> events = new ArrayList<>();
        Event event = new Event();
        event.setLabel("Concert for Artist");
        event.setArtist(artist);
        events.add(event);
        
        artist.setEvents(events);
        artistDao.updateArtist(artist);
        
        Response response = artistResource.getArtistById(artistId);
        
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        ArtistDto artistDto = (ArtistDto) response.getEntity();
        assertEquals(artistId, artistDto.getArtistId());
        assertEquals(artist.getName(), artistDto.getName());
    }

    @AfterAll
    public static void cleanUp() {
        GenericDao finalGenericDao = new GenericDao();
        finalGenericDao.deleteAllData();
    }
}