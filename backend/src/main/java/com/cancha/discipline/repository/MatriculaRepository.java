package com.cancha.discipline.repository;

import com.cancha.discipline.model.Matricula;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/** Acesso às matrículas dos alunos nas disciplinas. */
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

  boolean existsByAluno_IdAndDisciplina_Id(Long alunoId, Long disciplinaId);

  java.util.Optional<Matricula> findByAluno_IdAndDisciplina_Id(Long alunoId, Long disciplinaId);

  /** Alunos de uma turma, já com a conta carregada, em ordem alfabética. */
  @Query(
      "select m from Matricula m join fetch m.aluno a"
          + " where m.disciplina.id = :disciplinaId order by a.nome")
  List<Matricula> listarDaDisciplinaComAluno(@Param("disciplinaId") Long disciplinaId);

  /**
   * Matrículas de um único aluno, já com a disciplina carregada (evita uma consulta por
   * disciplina) e em ordem alfabética.
   */
  @Query(
      "select m from Matricula m join fetch m.disciplina d"
          + " where m.aluno.id = :alunoId order by d.nome")
  List<Matricula> listarDoAlunoComDisciplina(@Param("alunoId") Long alunoId);
}
