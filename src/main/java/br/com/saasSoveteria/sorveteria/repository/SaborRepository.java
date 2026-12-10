package br.com.saasSoveteria.sorveteria.repository;

import java.util.List;
import java.util.Optional;

import br.com.saasSoveteria.sorveteria.model.Sabor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaborRepository extends JpaRepository<Sabor, Long> {

    List<Sabor> findByLojaId(Long lojaId);

    Optional<Sabor> findByIdAndLojaId(Long id, Long lojaId);

    boolean existsByLojaIdAndNomeIgnoreCase(Long lojaId, String nome);

    boolean existsByLojaIdAndNomeIgnoreCaseAndIdNot(Long lojaId, String nome, Long id);
}