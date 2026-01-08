package it.uniroma3.siw.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "corsi")
public class Corso {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Il nome del corso è obbligatorio")
    private String nome;

    private String descrizione;

    private String istruttore;

    private String orario; // es. "Lunedì e Mercoledì 18:00-19:00"

    private Integer maxPartecipanti = 20;

    private String livello; // PRINCIPIANTE, INTERMEDIO, AVANZATO

    private String imageUrl;

    @ManyToMany(mappedBy = "corsi")
    private List<Membro> partecipanti = new ArrayList<>();

    public Corso() {
    }

    public Corso(String nome, String descrizione, String istruttore, String orario) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.istruttore = istruttore;
        this.orario = orario;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public String getIstruttore() {
        return istruttore;
    }

    public void setIstruttore(String istruttore) {
        this.istruttore = istruttore;
    }

    public String getOrario() {
        return orario;
    }

    public void setOrario(String orario) {
        this.orario = orario;
    }

    public Integer getMaxPartecipanti() {
        return maxPartecipanti;
    }

    public void setMaxPartecipanti(Integer maxPartecipanti) {
        this.maxPartecipanti = maxPartecipanti;
    }

    public String getLivello() {
        return livello;
    }

    public void setLivello(String livello) {
        this.livello = livello;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public List<Membro> getPartecipanti() {
        return partecipanti;
    }

    public void setPartecipanti(List<Membro> partecipanti) {
        this.partecipanti = partecipanti;
    }

    public int getNumeroPartecipanti() {
        return partecipanti != null ? partecipanti.size() : 0;
    }

    public boolean isDisponibile() {
        return maxPartecipanti == null || getNumeroPartecipanti() < maxPartecipanti;
    }
}
