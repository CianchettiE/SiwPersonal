package it.uniroma3.siw.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.siw.model.Corso;
import it.uniroma3.siw.model.Membro;
import it.uniroma3.siw.repository.CorsoRepository;
import it.uniroma3.siw.repository.MembroRepository;

@Service
public class CorsoService {

    @Autowired
    private CorsoRepository corsoRepository;

    @Autowired
    private MembroRepository membroRepository;

    public List<Corso> findAll() {
        return corsoRepository.findAll();
    }

    public Corso findById(Long id) {
        return corsoRepository.findById(id).orElse(null);
    }

    @Transactional
    public Corso save(Corso corso) {
        return corsoRepository.save(corso);
    }

    @Transactional
    public void deleteById(Long id) {
        corsoRepository.deleteById(id);
    }

    public List<Corso> findByLivello(String livello) {
        return corsoRepository.findByLivello(livello);
    }

    public List<Corso> searchByNome(String nome) {
        return corsoRepository.findByNomeContainingIgnoreCase(nome);
    }

    @Transactional
    public void iscriviMembro(Corso corsoParam, Membro membroParam) {
        // Reload BOTH entities from database to ensure they are managed by the
        // persistence context
        // CRITICAL: Use findByIdWithCorsi to eagerly load the corsi collection
        // Without this, Hibernate won't track changes to the lazy collection and won't
        // INSERT into join table
        Corso corso = corsoRepository.findById(corsoParam.getId()).orElse(null);
        if (corso == null) {
            throw new IllegalArgumentException("Corso non trovato");
        }

        // Use findByIdWithCorsi instead of findById to initialize the corsi collection
        // This is essential for Hibernate to detect changes and persist them to
        // membro_corso table
        Membro membro = membroRepository.findByIdWithCorsi(membroParam.getId()).orElse(null);
        if (membro == null) {
            throw new IllegalArgumentException("Membro non trovato");
        }

        if (corso.isDisponibile() && !membro.getCorsi().contains(corso)) {
            // Add to both sides of the bidirectional relationship
            membro.getCorsi().add(corso);
            corso.getPartecipanti().add(membro);

            // Save the owning side (Membro) to persist the relationship in the join table
            // Since Corso uses mappedBy="corsi", Membro is the owner of the relationship
            membroRepository.save(membro);
        }
    }

    @Transactional
    public void rimuoviMembro(Corso corso, Membro membro) {
        corso.getPartecipanti().remove(membro);
        membro.getCorsi().remove(corso);
        corsoRepository.save(corso);
    }
}
