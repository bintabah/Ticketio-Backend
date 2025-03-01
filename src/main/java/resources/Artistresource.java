package resources;

import java.util.List;
import java.util.stream.Collectors;

import dao.ArtistDao;
import domain.Artist;
import dto.ArtistDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

@Path("/artists")
@Produces("application/json")
@Tag(name = "Artistes", description = "API pour gérer les artistes")
public class Artistresource {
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
        ArtistDao artistDao = new ArtistDao();

        List<Artist> artists = artistDao.getAllArtists();
        return artists.stream()
                      .map(ArtistDto::new) // Transformation Artist → ArtistDto
                      .collect(Collectors.toList());
    }
}
