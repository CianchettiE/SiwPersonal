package it.uniroma3.siw.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import it.uniroma3.siw.model.SchedaEsercizio;
import it.uniroma3.siw.repository.SchedaEsercizioRepository;

@Service
public class SchedaEsercizioService {

    @Autowired
    private SchedaEsercizioRepository repository;

    @Transactional
    public SchedaEsercizio save(SchedaEsercizio schedaEsercizio) {
        return repository.save(schedaEsercizio);
    }

    public SchedaEsercizio findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
