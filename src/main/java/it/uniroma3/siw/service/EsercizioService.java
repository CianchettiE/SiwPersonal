package it.uniroma3.siw.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import it.uniroma3.siw.model.Esercizio;
import it.uniroma3.siw.repository.EsercizioRepository;

@Service
public class EsercizioService {

    @Autowired
    private EsercizioRepository esercizioRepository;

    @Transactional
    public Esercizio save(Esercizio esercizio) {
        return esercizioRepository.save(esercizio);
    }

    public Esercizio findById(Long id) {
        return esercizioRepository.findById(id).orElse(null);
    }

    public List<Esercizio> findAll() {
        return (List<Esercizio>) esercizioRepository.findAll();
    }

    @Transactional
    public void deleteById(Long id) {
        esercizioRepository.deleteById(id);
    }
}
