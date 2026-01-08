package it.uniroma3.siw.repository;

import org.springframework.data.repository.CrudRepository;
import it.uniroma3.siw.model.Esercizio;

public interface EsercizioRepository extends CrudRepository<Esercizio, Long> {
    Esercizio findByNome(String nome);
}
