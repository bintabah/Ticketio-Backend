package resources;

import java.util.List;
import java.util.stream.Collectors;

import dao.ArtistDao;
import domain.Artist;
import dto.ArtistDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/artists")
@Produces("application/json")
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Artists", description = "API to manage artists")
public class ArtistResource {
    private ArtistDao artistDao = new ArtistDao();

    @GET
    @Path("/{id}")
    @Operation(summary = "Get an artist by ID", description = "Returns a specific artist")
    @ApiResponse(responseCode = "200", description = "Artist found")
    @ApiResponse(responseCode = "404", description = "Artist not found")
    public Response getArtistById(@PathParam("id") Long id) {
        Artist artist = artistDao.getArtistById(id);
        if (artist == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(new ArtistDto(artist)).build();
    }

    @GET
    @Operation(summary = "Get all artists", description = "Returns all artists registered in the database", responses = {
            @ApiResponse(responseCode = "200", description = "List of artists retrieved successfully"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public List<ArtistDto> getAllArtists() {
        return artistDao.getAllArtists()
                .stream()
                .map(ArtistDto::new)
                .collect(Collectors.toList());
    }

    @POST
    @Operation(summary = "Add an artist", description = "Add a new artist")
    @ApiResponse(responseCode = "201", description = "Artist added")
    public Response createArtist(Artist artist) {
        artistDao.saveArtist(artist);

        return Response.status(Response.Status.CREATED).entity(new ArtistDto(artist)).build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update an artist", description = "Update an artist")
    @ApiResponse(responseCode = "200", description = "Artist updated")
    @ApiResponse(responseCode = "404", description = "Artist not found")
    @ApiResponse(responseCode = "400", description = "Invalid input")
    @ApiResponse(responseCode = "500", description = "Server error")
    public Response updateArtist(@PathParam("id") Long id, Artist artist) {
        try {
            if (id == null || artist == null) {
                System.err.println("Error updating artist: Invalid input - ID or artist is null");
                return Response.status(Response.Status.BAD_REQUEST)
                             .entity("Invalid input: ID and artist must not be null")
                             .build();
            }

            artist.setArtistId(id);
            Artist updatedArtist = artistDao.updateArtist(artist);
            if (updatedArtist == null) {
                System.err.println("Error updating artist: Artist with ID " + id + " not found");
                return Response.status(Response.Status.NOT_FOUND)
                             .entity("Artist with ID " + id + " not found")
                             .build();
            }
            return Response.ok(new ArtistDto(updatedArtist)).build();
        } catch (Exception e) {
            System.err.println("Error updating artist: " + e.getMessage());
            e.printStackTrace(); // Print full stack trace for debugging
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                         .entity("Error updating artist: " + e.getMessage())
                         .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete an artist", description = "Delete an artist")
    @ApiResponse(responseCode = "204", description = "Artist deleted")
    public Response deleteArtist(@PathParam("id") Long id) {
        artistDao.deleteArtist(id);
        
        return Response.status(Response.Status.NO_CONTENT).build();
    }
}
