package ada.tech;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class FilmeService {

    // busca todos os filmes disponiveis no db
    public List<Filme> buscarTodosFilmes() {
        return Filme.listAll();
    }

    // busca um filme por ID do PanacheEntity
    public Optional<Filme> buscarFilmePorId(Long id) {
        return Filme.findByIdOptional(id);
    }

    // busca um filme pelo ID do TMDB
    public Optional<Filme> buscarFilmePorTmdbId(Long tmdbId) {
        return Filme.find("tmdbId", tmdbId).firstResultOptional();
    }

    // busca por tittulo
    public List<Filme> buscarPorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return Filme.listAll(); // Se vazio, retorna tudo
        }
        String searchTerm = "%" + titulo.toLowerCase() + "%";

        return Filme.find("LOWER(title) LIKE ?1", searchTerm).list();
    }

}