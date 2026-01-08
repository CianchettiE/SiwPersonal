package it.uniroma3.siw.loader;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.siw.model.Corso;
import it.uniroma3.siw.model.Credentials;
import it.uniroma3.siw.model.Esercizio;
import it.uniroma3.siw.model.SchedaEsercizio;
import it.uniroma3.siw.model.Membro;
import it.uniroma3.siw.model.SchedaAllenamento;
import it.uniroma3.siw.repository.CorsoRepository;
import it.uniroma3.siw.repository.CredentialsRepository;
import it.uniroma3.siw.repository.EsercizioRepository;
import it.uniroma3.siw.repository.MembroRepository;
import it.uniroma3.siw.repository.SchedaAllenamentoRepository;
import it.uniroma3.siw.repository.SchedaEsercizioRepository;

@Component
public class DataLoader implements CommandLineRunner {

	@Autowired
	private CredentialsRepository credentialsRepository;

	@Autowired
	private MembroRepository membroRepository;

	@Autowired
	private CorsoRepository corsoRepository;

	@Autowired
	private SchedaAllenamentoRepository schedaRepository;

	@Autowired
	private EsercizioRepository esercizioRepository;

	@Autowired
	private SchedaEsercizioRepository schedaEsercizioRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	@Transactional
	public void run(String... args) throws Exception {
		createAdminUser();
		createDemoMember();
		createCourses();
	}

	private void createAdminUser() {
		if (credentialsRepository.findByUsername("admin").isEmpty()) {
			Membro admin = new Membro();
			admin.setNome("Admin");
			admin.setCognome("Sistema");
			admin.setEmail("admin@palestra.com");
			admin.setDataIscrizione(LocalDate.now());
			admin.setDataScadenza(LocalDate.now().plusYears(100));
			admin.setOauthProvider("LOCAL");
			admin = membroRepository.save(admin);

			Credentials credentials = new Credentials();
			credentials.setUsername("admin");
			credentials.setPassword(passwordEncoder.encode("admin"));
			credentials.setRole("ADMIN");
			credentials.setMembro(admin);
			credentialsRepository.save(credentials);

			System.out.println("================================================");
			System.out.println(" ADMIN CREATO: admin / admin");
			System.out.println("================================================");
		}
	}

	private void createDemoMember() {
		if (credentialsRepository.findByUsername("mario").isEmpty()) {
			// Membro demo
			Membro mario = new Membro();
			mario.setNome("Mario");
			mario.setCognome("Rossi");
			mario.setEmail("mario@email.com");
			mario.setTelefono("333-1234567");
			mario.setDataIscrizione(LocalDate.now().minusMonths(3));
			mario.setDataScadenza(LocalDate.now().plusMonths(9));
			mario.setOauthProvider("LOCAL");
			mario = membroRepository.save(mario);

			Credentials credentials = new Credentials();
			credentials.setUsername("mario");
			credentials.setPassword(passwordEncoder.encode("mario"));
			credentials.setRole("DEFAULT");
			credentials.setMembro(mario);
			credentialsRepository.save(credentials);

			// Scheda allenamento per Mario
			SchedaAllenamento scheda = new SchedaAllenamento();
			scheda.setNome("Scheda Full Body - Principiante");
			scheda.setDescrizione("Programma introduttivo per costruire le basi");
			scheda.setObiettivo("TONIFICAZIONE");
			scheda.setDataCreazione(LocalDate.now().minusWeeks(2));
			scheda.setDataScadenza(LocalDate.now().plusMonths(2));
			scheda.setMembro(mario);
			scheda.setAttiva(true);
			scheda = schedaRepository.save(scheda);

			// Esercizi
			// Esercizi
			createEsercizio(scheda, "Squat", "Esercizio fondamentale per le gambe", 4, "12", "Bilanciere", "LUNEDI",
					"GAMBE");
			createEsercizio(scheda, "Panca Piana", "Esercizio fondamentale per il petto", 4, "10", "30kg", "LUNEDI",
					"PETTO");
			createEsercizio(scheda, "Rematore", "Esercizio per la schiena con bilanciere", 4, "12", "20kg", "LUNEDI",
					"SCHIENA");
			createEsercizio(scheda, "Stacco", "Esercizio completo per la catena cinetica posteriore", 4, "8", "40kg",
					"MERCOLEDI", "GAMBE");
			createEsercizio(scheda, "Military Press", "Spinte sopra la testa per le spalle", 3, "12", "15kg",
					"MERCOLEDI", "SPALLE");
			createEsercizio(scheda, "Curl Bicipiti", "Curl con manubri", 3, "12", "10kg", "VENERDI", "BRACCIA");
			createEsercizio(scheda, "Tricipiti ai cavi", "Push down al cavo alto", 3, "15", "20kg", "VENERDI",
					"BRACCIA");
			createEsercizio(scheda, "Plank", "Esercizio isometrico per addome", 3, "60sec", "Bodyweight", "VENERDI",
					"ADDOME");

			System.out.println(" MEMBRO DEMO CREATO: mario / mario");
		}
	}

	private void createCourses() {
		if (corsoRepository.count() == 0) {
			createCorso("Yoga", "Lezione di yoga per rilassamento e flessibilità",
					"Laura Bianchi", "Martedì e Giovedì 10:00-11:00",
					"PRINCIPIANTE", 20);

			createCorso("CrossFit", "Allenamento funzionale ad alta intensità",
					"Marco Verdi", "Lunedì-Mercoledì-Venerdì 18:00-19:00",
					"AVANZATO", 15);

			createCorso("Pilates", "Esercizi per core, postura e controllo corporeo",
					"Giulia Neri", "Martedì e Giovedì 19:00-20:00",
					"INTERMEDIO", 18);

			createCorso("Spinning", "Lezione di ciclismo indoor con musica",
					"Andrea Russo", "Lunedì-Mercoledì-Venerdì 07:00-08:00",
					"INTERMEDIO", 25);

			createCorso("Zumba", "Fitness dance con ritmi latinoamericani",
					"Elena Costa", "Sabato 11:00-12:00",
					"PRINCIPIANTE", 30);

			createCorso("Boxe", "Corso di boxe e tecniche di combattimento",
					"Roberto Ferro", "Martedì e Giovedì 20:00-21:30",
					"AVANZATO", 12);

			System.out.println(" 6 CORSI DI ESEMPIO CREATI");
		}
	}

	private void createEsercizio(SchedaAllenamento scheda, String nome, String descrizione, int serie,
			String reps, String peso, String giorno, String gruppo) {

		// 1. Create or Find Catalog Item
		Esercizio catalogItem = esercizioRepository.findByNome(nome);
		if (catalogItem == null) {
			catalogItem = new Esercizio();
			catalogItem.setNome(nome);
			catalogItem.setDescrizione(descrizione);
			catalogItem.setGruppoMuscolare(gruppo);
			catalogItem = esercizioRepository.save(catalogItem);
		}

		// 2. Create Schedule Item (SchedaEsercizio)
		SchedaEsercizio se = new SchedaEsercizio();
		se.setEsercizio(catalogItem);
		se.setScheda(scheda);
		se.setSerie(serie);
		se.setRipetizioni(reps);
		se.setPeso(peso);
		se.setGiornoSettimana(giorno);
		se.setTempoRecupero("90 sec");

		schedaEsercizioRepository.save(se);
	}

	private void createCorso(String nome, String desc, String istruttore,
			String orario, String livello, int max) {
		Corso c = new Corso();
		c.setNome(nome);
		c.setDescrizione(desc);
		c.setIstruttore(istruttore);
		c.setOrario(orario);
		c.setLivello(livello);
		c.setMaxPartecipanti(max);
		corsoRepository.save(c);
	}
}
