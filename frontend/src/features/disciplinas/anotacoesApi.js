import { requisicao } from '../../shared/api/client'

// O back devolve a data como `dataCriacao`; as telas leem `criadaEm`.
const daApi = (anotacao) => ({
  ...anotacao,
  criadaEm: anotacao.criadaEm ?? anotacao.dataCriacao,
})

const caminho = (disciplinaId) =>
  `/disciplinas/${encodeURIComponent(disciplinaId)}/anotacoes`

/** Anotações do aluno autenticado na disciplina (GET /disciplinas/{id}/anotacoes). */
export function listarAnotacoes(disciplinaId, signal) {
  return requisicao(caminho(disciplinaId), { signal }).then((lista) =>
    (lista ?? []).map(daApi),
  )
}

/**
 * Anotações do aluno autenticado em todas as matérias (GET /anotacoes), cada
 * uma com `disciplinaId` e `disciplinaNome`.
 */
export function listarTodasAnotacoes(signal) {
  return requisicao('/anotacoes', { signal }).then((lista) =>
    (lista ?? []).map(daApi),
  )
}

/**
 * Cria uma anotação do aluno autenticado na disciplina
 * (POST /disciplinas/{id}/anotacoes). A API devolve a anotação criada.
 */
export function criarAnotacao(disciplinaId, { titulo, texto }) {
  return requisicao(caminho(disciplinaId), {
    method: 'POST',
    dados: { titulo, texto },
  }).then(daApi)
}

/**
 * Atualiza uma anotação do aluno (PUT /disciplinas/{id}/anotacoes/{anotacaoId}).
 * A API devolve a anotação atualizada.
 */
export function atualizarAnotacao(disciplinaId, anotacaoId, { titulo, texto }) {
  return requisicao(
    `${caminho(disciplinaId)}/${encodeURIComponent(anotacaoId)}`,
    {
      method: 'PUT',
      dados: { titulo, texto },
    },
  ).then(daApi)
}

/** Exclui uma anotação do aluno (DELETE /disciplinas/{id}/anotacoes/{anotacaoId}). */
export function excluirAnotacao(disciplinaId, anotacaoId) {
  return requisicao(
    `${caminho(disciplinaId)}/${encodeURIComponent(anotacaoId)}`,
    {
      method: 'DELETE',
    },
  )
}
