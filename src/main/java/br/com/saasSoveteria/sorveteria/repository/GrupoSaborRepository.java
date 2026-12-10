package br.com.saasSoveteria.sorveteria.repository;

import br.com.saasSoveteria.sorveteria.model.GrupoSabor;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GrupoSaborRepository extends JpaRepository<GrupoSabor, Long> {
    List<GrupoSabor>findByLojaId(Long lojaId);

    Optional<GrupoSabor> findByIdAndLojaId(Long id, Long lojaId);

    boolean existsByLojaIdAndNomeIgnoreCase(Long lojaId,String nome);


    boolean  existsByLojaIdAndNomeIgnoreCaseAndIdNot(Long lojaId, String limpo, Long id);
}
