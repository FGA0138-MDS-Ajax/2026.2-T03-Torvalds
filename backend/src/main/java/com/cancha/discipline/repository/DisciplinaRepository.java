package com.cancha.discipline.repository;

import com.cancha.discipline.model.Disciplina;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/** Acesso às disciplinas. */
public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {

  List<Disciplina> findByNomeIn(Collection<String> nomes);

  Optional<Disciplina> findByNomeAndPeriodoLetivo(String nome, String periodoLetivo);

  /** Turmas de que o Representante cuida, em ordem alfabética. */
  @Query(
      "select d from Disciplina d join d.representantes r"
          + " where r.id = :representanteId order by d.nome")
  List<Disciplina> listarDoRepresentante(@Param("representanteId") Long representanteId);
}
