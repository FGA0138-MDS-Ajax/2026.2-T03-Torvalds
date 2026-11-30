import { requisicao } from '../../shared/api/client'

// Rotas do Representante Escolar (US11, #214).
export const listarDisciplinasOficiais = (signal) =>
  requisicao('/representante/disciplinas', { signal })

export const detalharDisciplina = (id, signal) =>
  requisicao(`/representante/disciplinas/${id}`, { signal })

export const listarAlunos = (disciplinaId, signal) =>
  requisicao(`/representante/disciplinas/${disciplinaId}/alunos`, { signal })

export const removerAluno = (disciplinaId, alunoId) =>
  requisicao(`/representante/disciplinas/${disciplinaId}/alunos/${alunoId}`, {
    method: 'DELETE',
  })

export const listarAlunosCadastrados = (signal) =>
  requisicao('/representante/alunos', { signal })

export const matricularAluno = (disciplinaId, alunoId) =>
  requisicao(`/representante/disciplinas/${disciplinaId}/alunos`, {
    method: 'POST',
    dados: { alunoId },
  })

export const publicarAtividade = (disciplinaId, dados) =>
  requisicao(`/disciplinas/${disciplinaId}/atividades`, {
    method: 'POST',
    dados,
  })

export const editarAtividade = (id, dados) =>
  requisicao(`/atividades/${id}`, { method: 'PUT', dados })

export const excluirAtividade = (id) =>
  requisicao(`/atividades/${id}`, { method: 'DELETE' })

export const publicarMaterial = (disciplinaId, dados) =>
  requisicao(`/disciplinas/${disciplinaId}/conteudos`, {
    method: 'POST',
    dados,
  })

export const editarMaterial = (id, dados) =>
  requisicao(`/conteudos/${id}`, { method: 'PUT', dados })

export const excluirMaterial = (id) =>
  requisicao(`/conteudos/${id}`, { method: 'DELETE' })
