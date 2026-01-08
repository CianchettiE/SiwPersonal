package it.uniroma3.siw.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class SchedaEsercizio {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Integer serie;

    private String ripetizioni;

    private String peso;

    private String tempoRecupero;

    private String note;

    private String giornoSettimana;

    @ManyToOne
    private Esercizio esercizio;

    @ManyToOne
    private SchedaAllenamento scheda;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getSerie() {
        return serie;
    }

    public void setSerie(Integer serie) {
        this.serie = serie;
    }

    public String getRipetizioni() {
        return ripetizioni;
    }

    public void setRipetizioni(String ripetizioni) {
        this.ripetizioni = ripetizioni;
    }

    public String getPeso() {
        return peso;
    }

    public void setPeso(String peso) {
        this.peso = peso;
    }

    public String getTempoRecupero() {
        return tempoRecupero;
    }

    public void setTempoRecupero(String tempoRecupero) {
        this.tempoRecupero = tempoRecupero;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getGiornoSettimana() {
        return giornoSettimana;
    }

    public void setGiornoSettimana(String giornoSettimana) {
        this.giornoSettimana = giornoSettimana;
    }

    public Esercizio getEsercizio() {
        return esercizio;
    }

    public void setEsercizio(Esercizio esercizio) {
        this.esercizio = esercizio;
    }

    public SchedaAllenamento getScheda() {
        return scheda;
    }

    public void setScheda(SchedaAllenamento scheda) {
        this.scheda = scheda;
    }
}
