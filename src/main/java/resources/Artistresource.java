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
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/artists")
@Produces("application/json")
@Tag(name = "Artistes", description = "API pour gérer les artistes")
@Consumes(MediaType.APPLICATION_JSON)
public class Artistresource {
    private ArtistDao artistDao = new ArtistDao();
    @GET
    @Operation(
    summary = "Récupérer la liste des artistes",
    description = "Retourne tous les artistes enregistrés dans la base de données",
    responses = {
        @ApiResponse(responseCode = "200", description = "Liste des artistes récupérée avec succès"),
        @ApiResponse(responseCode = "500", description = "Erreur serveur")
    }
)
    public List<ArtistDto> getAllArtists() {

        List<Artist> artists = artistDao.getAllArtists();
        return artists.stream()
                      .map(ArtistDto::new)
                      .collect(Collectors.toList());
    }

    @POST
    @Operation(summary = "Ajouter un artiste", description = "Ajoute un nouvel artiste")
    @ApiResponse(responseCode = "201", description = "Artiste ajouté")
    public Response createArtist(Artist artist) {
        artistDao.saveArtist(artist);
        return Response.status(Response.Status.CREATED).entity(new ArtistDto(artist)).build();
    }
}
