package ada.tech;

import com.fasterxml.jackson.annotation.JsonBackReference;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "spoken_language")
public class IdiomaFilme extends PanacheEntity {

    @JoinColumn(name = "filme_id")
    @ManyToOne
    @JsonBackReference
    private Filme filme;

    private String englishName;

    // Código ISO 639-1 (Ex: en, pt)
    private String iso639_1;

    // Nome original
    private String name;


    public IdiomaFilme() {
    }

    public IdiomaFilme(String englishName, String iso639_1, String name) {
        this.englishName = englishName;
        this.iso639_1 = iso639_1;
        this.name = name;
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }


    public String getEnglishName() {
        return englishName;
    }

    public void setEnglishName(String englishName) {
        this.englishName = englishName;
    }

    public String getIso639_1() {
        return iso639_1;
    }

    public void setIso639_1(String iso639_1) {
        this.iso639_1 = iso639_1;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
