package ada.tech;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "genero")
public class Genero extends PanacheEntity {

    // O ID do banco de dados (chave primária) é herdado de PanacheEntity

    // ID original do The Movie DB (TMDB).
    // Usamos 'tmdbId' para evitar conflito com o 'id' herdado de PanacheEntity
    private Integer tmdbId;

    @ManyToOne
    private Filme filme;

    // Nome do gênero (Ex: "Horror", "Thriller")
    private String name;

    // --- CONSTRUTORES ---

    public Genero() {
        // Construtor vazio necessário para o JPA/Hibernate
    }

    public Genero(Integer tmdbId, String name) {
        this.tmdbId = tmdbId;
        this.name = name;
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }
// --- GETTERS E SETTERS ---

    public Integer getTmdbId() {
        return tmdbId;
    }

    public void setTmdbId(Integer tmdbId) {
        this.tmdbId = tmdbId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}