package it.uniroma3.siw.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.siw.model.Membro;
import it.uniroma3.siw.repository.MembroRepository;

@Service
public class MembroService {

	@Autowired
	private MembroRepository membroRepository;

	@Transactional
	public Membro save(Membro membro) {
		return membroRepository.save(membro);
	}

	public Membro findById(Long id) {
		return membroRepository.findById(id).orElse(null);
	}

	// Find Membro by ID with corsi collection eagerly loaded
	public Membro findByIdWithCorsi(Long id) {
		return membroRepository.findByIdWithCorsi(id).orElse(null);
	}

	public List<Membro> findAll() {
		return membroRepository.findAll();
	}

	public Optional<Membro> findByEmail(String email) {
		return membroRepository.findByEmail(email);
	}

	public boolean existsByEmail(String email) {
		return membroRepository.existsByEmail(email);
	}

	public List<Membro> findMembriAttivi() {
		return membroRepository.findByAttivo(true);
	}

	public List<Membro> findAbbonatiScaduti() {
		return membroRepository.findByDataScadenzaBefore(LocalDate.now());
	}

	public List<Membro> findAbbonatiValidi() {
		return membroRepository.findByDataScadenzaAfter(LocalDate.now());
	}

	public List<Membro> searchByNome(String query) {
		return membroRepository.findByNomeContainingIgnoreCaseOrCognomeContainingIgnoreCase(query, query);
	}

	@Transactional
	public void rinnovaAbbonamento(Membro membro, int mesi) {
		LocalDate nuovaScadenza;
		if (membro.getDataScadenza() != null && membro.getDataScadenza().isAfter(LocalDate.now())) {
			// Se abbonamento ancora valido, aggiungi mesi dalla scadenza attuale
			nuovaScadenza = membro.getDataScadenza().plusMonths(mesi);
		} else {
			// Abbonamento scaduto o nuovo, parte da oggi
			nuovaScadenza = LocalDate.now().plusMonths(mesi);
		}
		membro.setDataScadenza(nuovaScadenza);
		membro.setAttivo(true);
		membroRepository.save(membro);
	}

	@Transactional
	public void disattivaMembro(Membro membro) {
		membro.setAttivo(false);
		membroRepository.save(membro);
	}

	@Transactional
	public void attivaMembro(Membro membro) {
		membro.setAttivo(true);
		membroRepository.save(membro);
	}

	@Transactional
	public void deleteById(Long id) {
		membroRepository.deleteById(id);
	}
}
