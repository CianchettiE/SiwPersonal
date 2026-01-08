package it.uniroma3.siw.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "schede_allenamento")
public class SchedaAllenamento {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Il nome della scheda è obbligatorio")
    private String nome;

    private String descrizione;

    private String obiettivo; // MASSA, DEFINIZIONE, FORZA, DIMAGRIMENTO, TONIFICAZIONE

    private LocalDate dataCreazione;

    private LocalDate dataScadenza;

    private Boolean attiva = true;

    @ManyToOne
    private Membro membro;

    @OneToMany(mappedBy = "scheda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SchedaEsercizio> esercizi = new ArrayList<>();

    public SchedaAllenamento() {
        this.dataCreazione = LocalDate.now();
    }

    public SchedaAllenamento(String nome, String obiettivo, Membro membro) {
        this.nome = nome;
        this.obiettivo = obiettivo;
        this.membro = membro;
        this.dataCreazione = LocalDate.now();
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

    public String getObiettivo() {
        return obiettivo;
    }

    public void setObiettivo(String obiettivo) {
        this.obiettivo = obiettivo;
    }

    public LocalDate getDataCreazione() {
        return dataCreazione;
    }

    public void setDataCreazione(LocalDate dataCreazione) {
        this.dataCreazione = dataCreazione;
    }

    public LocalDate getDataScadenza() {
        return dataScadenza;
    }

    public void setDataScadenza(LocalDate dataScadenza) {
        this.dataScadenza = dataScadenza;
    }

    public Boolean getAttiva() {
        return attiva;
    }

    public void setAttiva(Boolean attiva) {
        this.attiva = attiva;
    }

    public Membro getMembro() {
        return membro;
    }

    public void setMembro(Membro membro) {
        this.membro = membro;
    }

    public List<SchedaEsercizio> getEsercizi() {
        return esercizi;
    }

    public void setEsercizi(List<SchedaEsercizio> esercizi) {
        this.esercizi = esercizi;
    }

    public void addEsercizio(SchedaEsercizio esercizio) {
        esercizi.add(esercizio);
        esercizio.setScheda(this);
    }

    public void removeEsercizio(SchedaEsercizio esercizio) {
        esercizi.remove(esercizio);
        esercizio.setScheda(null);
    }
}
