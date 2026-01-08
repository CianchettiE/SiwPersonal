package it.uniroma3.siw.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.siw.model.SchedaEsercizio;
import it.uniroma3.siw.model.Membro;
import it.uniroma3.siw.model.SchedaAllenamento;
import it.uniroma3.siw.repository.SchedaEsercizioRepository;
import it.uniroma3.siw.repository.SchedaAllenamentoRepository;

@Service
public class SchedaAllenamentoService {

    @Autowired
    private SchedaAllenamentoRepository schedaRepository;

    @Autowired
    private SchedaEsercizioRepository schedaEsercizioRepository;

    public List<SchedaAllenamento> findAll() {
        return schedaRepository.findAll();
    }

    public SchedaAllenamento findById(Long id) {
        return schedaRepository.findById(id).orElse(null);
    }

    public List<SchedaAllenamento> findByMembro(Membro membro) {
        return schedaRepository.findByMembro(membro);
    }

    public List<SchedaAllenamento> findActiveByMembro(Membro membro) {
        return schedaRepository.findByMembroAndAttiva(membro, true);
    }

    public List<SchedaAllenamento> findPastByMembro(Membro membro) {
        return schedaRepository.findByMembroAndAttiva(membro, false);
    }

    @Transactional
    public SchedaAllenamento save(SchedaAllenamento scheda) {
        if (scheda.getDataCreazione() == null) {
            scheda.setDataCreazione(LocalDate.now());
        }
        return schedaRepository.save(scheda);
    }

    @Transactional
    public SchedaAllenamento createForMembro(String nome, String obiettivo, Membro membro) {
        SchedaAllenamento scheda = new SchedaAllenamento();
        scheda.setNome(nome);
        scheda.setObiettivo(obiettivo);
        scheda.setMembro(membro);
        scheda.setDataCreazione(LocalDate.now());
        scheda.setDataScadenza(LocalDate.now().plusMonths(2)); // Scheda valida 2 mesi
        scheda.setAttiva(true);
        return schedaRepository.save(scheda);
    }

    @Transactional
    public void deleteById(Long id) {
        schedaRepository.deleteById(id);
    }

    @Transactional
    public void disattiva(SchedaAllenamento scheda) {
        scheda.setAttiva(false);
        schedaRepository.save(scheda);
    }

    @Transactional
    public SchedaEsercizio addEsercizio(SchedaAllenamento scheda, SchedaEsercizio esercizio) {
        // Set the relationship and save directly with schedaEsercizioRepository
        esercizio.setScheda(scheda);
        esercizio.setId(null); // Ensure it's treated as a new entity
        return schedaEsercizioRepository.save(esercizio);
    }

    @Transactional
    public void removeEsercizio(SchedaEsercizio esercizio) {
        // Delete directly using repository
        if (esercizio != null) {
            schedaEsercizioRepository.delete(esercizio);
        }
    }

    @Transactional
    public void removeEsercizio(Long id) {
        schedaEsercizioRepository.deleteById(id);
    }

    public List<SchedaEsercizio> getEserciziByGiorno(SchedaAllenamento scheda, String giorno) {
        return schedaEsercizioRepository.findBySchedaAndGiornoSettimana(scheda, giorno);
    }
}
