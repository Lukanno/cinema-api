package ada.tech;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import com.fasterxml.jackson.annotation.JsonBackReference; // Novo import

@Entity
@Table(name = "genero")
public class Genero extends PanacheEntity {

    private Integer tmdbId;
    @JoinColumn(name = "filme_id") // Coluna que liga ao filme
    @JsonBackReference
    @ManyToOne
    private Filme filme;

    // Nome do gênero
    private String name;


    public Genero() {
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