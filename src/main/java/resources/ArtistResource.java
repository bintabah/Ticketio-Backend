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
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/artists")
@Produces("application/json")
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Artistes", description = "API pour gérer les artistes")
public class ArtistResource {
    private ArtistDao artistDao = new ArtistDao();

    @GET
    @Path("/{id}")
    @Operation(summary = "Récupérer un artiste par ID", description = "Retourne un artiste spécifique")
    @ApiResponse(responseCode = "200", description = "Artiste trouvé")
    @ApiResponse(responseCode = "404", description = "Artiste non trouvé")
    public Response getArtistById(@PathParam("id") Long id) {
        Artist artist = artistDao.getArtistById(id);
        if (artist == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(new ArtistDto(artist)).build();
    }

    @GET
    @Operation(summary = "Récupérer la liste des artistes", description = "Retourne tous les artistes enregistrés dans la base de données", responses = {
            @ApiResponse(responseCode = "200", description = "Liste des artistes récupérée avec succès"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur")
    })
    public List<ArtistDto> getAllArtists() {
        List<Artist> artists = artistDao.getAllArtists();

        return artists.stream()
                .map(ArtistDto::new)
                .collect(Collectors.toList());
    }

    @POST
    @Path("/create")
    @Operation(summary = "Ajouter un artiste", description = "Ajoute un nouvel artiste")
    @ApiResponse(responseCode = "201", description = "Artiste ajouté")
    public Response createArtist(Artist artist) {
        artistDao.saveArtist(artist);

        return Response.status(Response.Status.CREATED).entity(new ArtistDto(artist)).build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Mettre à jour un artiste", description = "Met à jour un artiste")
    @ApiResponse(responseCode = "200", description = "Artiste mis à jour")
    public Response updateArtist(@PathParam("id") Long id, Artist artist) {
        artist.setArtistId(id);
        artistDao.updateArtist(artist);

        return Response.status(Response.Status.OK).entity(new ArtistDto(artist)).build();
    }

    @PATCH
    @Path("/{id}")
    @Operation(summary = "Mettre à jour partiellement un artiste", description = "Met à jour partiellement un artiste")
    @ApiResponse(responseCode = "200", description = "Artiste mis à jour")
    public Response partialUpdateArtist(@PathParam("id") Long id, Artist artist) {
        artist.setArtistId(id);
        artistDao.partialUpdateArtist(artist);

        return Response.status(Response.Status.OK).entity(new ArtistDto(artist)).build();
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Supprimer un artiste", description = "Supprime un artiste")
    @ApiResponse(responseCode = "204", description = "Artiste supprimé")
    public Response deleteArtist(@PathParam("id") Long id) {
        artistDao.deleteArtist(id);
        
        return Response.status(Response.Status.NO_CONTENT).build();
    }
}
