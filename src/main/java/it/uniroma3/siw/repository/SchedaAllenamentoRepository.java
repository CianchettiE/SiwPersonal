package it.uniroma3.siw.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import it.uniroma3.siw.model.Membro;
import it.uniroma3.siw.model.SchedaAllenamento;

@Repository
public interface SchedaAllenamentoRepository extends CrudRepository<SchedaAllenamento, Long> {

    List<SchedaAllenamento> findAll();

    List<SchedaAllenamento> findByMembro(Membro membro);

    List<SchedaAllenamento> findByMembroAndAttiva(Membro membro, Boolean attiva);

    List<SchedaAllenamento> findByObiettivo(String obiettivo);
}
