package com.cancha.agenda.service;

import com.cancha.agenda.dto.ProgressoResponse;
import com.cancha.agenda.repository.EntregaRepository;
import com.cancha.agenda.repository.ProgressoAtividadeRepository;
import com.cancha.discipline.service.DisciplinaService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Calcula o progresso agregado de entregas de um aluno em todas as disciplinas matriculadas.
 *
 * <p>As disciplinas do aluno vêm do {@link DisciplinaService}, e não direto do repositório de
 * matrículas, porque o módulo agenda só conversa com o módulo de disciplinas pelos serviços dele
 * (Documento de Arquitetura, DEF-044).
 */
@Service
public class ProgressoService {

  private final DisciplinaService disciplinas;
  private final EntregaRepository entregas;
  private final ProgressoAtividadeRepository progressos;

  public ProgressoService(
      DisciplinaService disciplinas,
      EntregaRepository entregas,
      ProgressoAtividadeRepository progressos) {
    this.disciplinas = disciplinas;
    this.entregas = entregas;
    this.progressos = progressos;
  }

  @Transactional(readOnly = true)
  public ProgressoResponse calcular(Long alunoId) {
    List<Long> disciplinaIds = disciplinas.idsDasDisciplinasDoAluno(alunoId);
    if (disciplinaIds.isEmpty()) {
      return new ProgressoResponse(0, 0, 0);
    }

    long total =
        entregas.contarPorDisciplina(disciplinaIds).stream()
            .mapToLong(contagem -> contagem.quantidade())
            .sum();
    long concluidas =
        progressos.contarConcluidasPorDisciplina(alunoId, disciplinaIds).stream()
            .mapToLong(contagem -> contagem.quantidade())
            .sum();
    int percentual = total == 0 ? 0 : (int) Math.round(concluidas * 100.0 / total);

    return new ProgressoResponse(concluidas, total, percentual);
  }
}
