package it.uniroma3.siw.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import it.uniroma3.siw.model.Membro;

@Repository
public interface MembroRepository extends CrudRepository<Membro, Long> {

	List<Membro> findAll();

	Optional<Membro> findByEmail(String email);

	List<Membro> findByAttivo(Boolean attivo);

	List<Membro> findByDataScadenzaBefore(LocalDate data);

	List<Membro> findByDataScadenzaAfter(LocalDate data);

	List<Membro> findByNomeContainingIgnoreCaseOrCognomeContainingIgnoreCase(String nome, String cognome);

	// Per collegamento account Google
	Optional<Membro> findByGoogleEmail(String googleEmail);

	boolean existsByEmail(String email);

	boolean existsByGoogleEmail(String googleEmail);

	// Custom query to fetch Membro with corsi collection eagerly loaded
	@Query("SELECT m FROM Membro m LEFT JOIN FETCH m.corsi WHERE m.id = :id")
	Optional<Membro> findByIdWithCorsi(@Param("id") Long id);
}
