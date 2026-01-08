package it.uniroma3.siw.repository;

import org.springframework.data.repository.CrudRepository;
import it.uniroma3.siw.model.SchedaEsercizio;

import java.util.List;
import it.uniroma3.siw.model.SchedaAllenamento;

public interface SchedaEsercizioRepository extends CrudRepository<SchedaEsercizio, Long> {
    List<SchedaEsercizio> findBySchedaAndGiornoSettimana(SchedaAllenamento scheda, String giornoSettimana);
}
