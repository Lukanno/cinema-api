package ada.tech;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference; // Novo import

@Entity
@Table(name = "filme")
public class Filme extends PanacheEntity {

    private Long tmdbId;
    private Integer runtime;
    private String title;
    private String originalTitle;

    @Column(columnDefinition = "TEXT")  //texto longos
    private String overview;

    private String releaseDate;

    @JsonManagedReference
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "filme")
    private List<Genero> generos = new ArrayList<>();



    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "filme")
    private List<IdiomaFilme> idiomas = new ArrayList<>();


    public Filme() {
    }


    public Long getTmdbId() {
        return tmdbId;
    }

    public void setTmdbId(Long tmdbId) {
        this.tmdbId = tmdbId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<IdiomaFilme> getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(List<IdiomaFilme> idiomas) {
        this.idiomas = idiomas;
    }

    public List<Genero> getGeneros() {
        return generos;
    }

    public void setGeneros(List<Genero> generos) {
        this.generos = generos;
    }

    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getOriginalTitle() {
        return originalTitle;
    }

    public void setOriginalTitle(String originalTitle) {
        this.originalTitle = originalTitle;
    }
    public Integer getRuntime() {
        return runtime;
    }

    public void setRuntime(Integer runtime) {
        this.runtime = runtime;
    }

}