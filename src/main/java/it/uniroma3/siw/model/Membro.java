package it.uniroma3.siw.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "membri")
public class Membro {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@NotBlank(message = "Il nome è obbligatorio")
	private String nome;

	@NotBlank(message = "Il cognome è obbligatorio")
	private String cognome;

	@Email(message = "Email non valida")
	@Column(unique = true)
	private String email;

	private String telefono;

	private LocalDate dataIscrizione;

	private LocalDate dataScadenza;

	private Boolean attivo = true;

	private String oauthProvider; // LOCAL, GOOGLE

	// Email Google collegata (per login con Google)
	@Column(unique = true)
	private String googleEmail;

	@ManyToMany
	@JoinTable(name = "membro_corso", joinColumns = @JoinColumn(name = "membro_id"), inverseJoinColumns = @JoinColumn(name = "corso_id"))
	private List<Corso> corsi = new ArrayList<>();

	@OneToMany(mappedBy = "membro", cascade = CascadeType.ALL)
	private List<SchedaAllenamento> schedeAllenamento = new ArrayList<>();

	public Membro() {
		this.dataIscrizione = LocalDate.now();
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

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public LocalDate getDataIscrizione() {
		return dataIscrizione;
	}

	public void setDataIscrizione(LocalDate dataIscrizione) {
		this.dataIscrizione = dataIscrizione;
	}

	public LocalDate getDataScadenza() {
		return dataScadenza;
	}

	public void setDataScadenza(LocalDate dataScadenza) {
		this.dataScadenza = dataScadenza;
	}

	public Boolean getAttivo() {
		return attivo;
	}

	public void setAttivo(Boolean attivo) {
		this.attivo = attivo;
	}

	public String getOauthProvider() {
		return oauthProvider;
	}

	public void setOauthProvider(String oauthProvider) {
		this.oauthProvider = oauthProvider;
	}

	public List<Corso> getCorsi() {
		return corsi;
	}

	public void setCorsi(List<Corso> corsi) {
		this.corsi = corsi;
	}

	public List<SchedaAllenamento> getSchedeAllenamento() {
		return schedeAllenamento;
	}

	public void setSchedeAllenamento(List<SchedaAllenamento> schedeAllenamento) {
		this.schedeAllenamento = schedeAllenamento;
	}

	public String getNomeCompleto() {
		return nome + " " + cognome;
	}

	public boolean isAbbonamentoAttivo() {
		return dataScadenza != null && dataScadenza.isAfter(LocalDate.now());
	}

	public void addCorso(Corso corso) {
		if (!corsi.contains(corso)) {
			corsi.add(corso);
			corso.getPartecipanti().add(this);
		}
	}

	public void removeCorso(Corso corso) {
		corsi.remove(corso);
		corso.getPartecipanti().remove(this);
	}

	public String getGoogleEmail() {
		return googleEmail;
	}

	public void setGoogleEmail(String googleEmail) {
		this.googleEmail = googleEmail;
	}

	public boolean isGoogleLinked() {
		return googleEmail != null && !googleEmail.isEmpty();
	}
}
