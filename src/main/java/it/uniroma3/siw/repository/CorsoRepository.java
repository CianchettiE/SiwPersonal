package it.uniroma3.siw.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import it.uniroma3.siw.model.Corso;

@Repository
public interface CorsoRepository extends CrudRepository<Corso, Long> {

    List<Corso> findAll();

    List<Corso> findByLivello(String livello);

    List<Corso> findByNomeContainingIgnoreCase(String nome);

    List<Corso> findByIstruttoreContainingIgnoreCase(String istruttore);
}
