package com.cancha.agenda;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.cancha.agenda.dto.ProgressoResponse;
import com.cancha.agenda.repository.EntregaRepository;
import com.cancha.agenda.repository.ProgressoAtividadeRepository;
import com.cancha.agenda.service.ProgressoService;
import com.cancha.discipline.service.DisciplinaService;
import java.util.List;
import org.junit.jupiter.api.Test;

/** O progresso usa o serviço de disciplinas, não o repositório de matrículas (DEF-044, #169). */
class ProgressoServiceTest {

  private final DisciplinaService disciplinas = mock(DisciplinaService.class);
  private final EntregaRepository entregas = mock(EntregaRepository.class);
  private final ProgressoAtividadeRepository progressos = mock(ProgressoAtividadeRepository.class);
  private final ProgressoService service = new ProgressoService(disciplinas, entregas, progressos);

  @Test
  void alunoSemDisciplinasTemProgressoZeroSemConsultarAsEntregas() {
    when(disciplinas.idsDasDisciplinasDoAluno(7L)).thenReturn(List.of());

    assertThat(service.calcular(7L)).isEqualTo(new ProgressoResponse(0, 0, 0));
    verifyNoInteractions(entregas, progressos);
  }

  @Test
  void disciplinasSemEntregasDaoPercentualZero() {
    when(disciplinas.idsDasDisciplinasDoAluno(7L)).thenReturn(List.of(1L));
    when(entregas.contarPorDisciplina(any())).thenReturn(List.of());
    when(progressos.contarConcluidasPorDisciplina(any(), any())).thenReturn(List.of());

    assertThat(service.calcular(7L)).isEqualTo(new ProgressoResponse(0, 0, 0));
  }
}
