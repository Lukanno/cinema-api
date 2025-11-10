package ada.tech;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/filmes")
@Produces(MediaType.APPLICATION_JSON)
public class FilmeResource {

    @Inject
    FilmeService filmeService;

    // GET /filmes
    @GET
    public List<Filme> listarTodos() {
        return filmeService.buscarTodosFilmes();
    }

    //  GET /filmes/{id}
    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        return filmeService.buscarFilmePorId(id)
                .map(filme -> Response.ok(filme).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    //  /filmes/tmdb/{tmdbId}
    @GET
    @Path("/tmdb/{tmdbId}")
    public Response buscarPorTmdbId(@PathParam("tmdbId") Long tmdbId) {
        return filmeService.buscarFilmePorTmdbId(tmdbId)
                .map(filme -> Response.ok(filme).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    // /filmes/search?title=frank
     @GET
     @Path("/search")
     public List<Filme> buscarPorTitulo(@QueryParam("title") String title) {
         if (title != null && !title.trim().isEmpty()) {
             return filmeService.buscarPorTitulo(title);
         }
         return filmeService.buscarTodosFilmes();
     }
}