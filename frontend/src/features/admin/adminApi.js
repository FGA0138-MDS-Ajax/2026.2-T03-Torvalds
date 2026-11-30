import { requisicao } from '../../shared/api/client'

// Rotas do Administrador (US12). Todas exigem token de Administrador.
export const listarContas = (signal) =>
  requisicao('/admin/usuarios', { signal })

export const alterarPerfil = (id, papel) =>
  requisicao(`/admin/usuarios/${id}/papel`, {
    method: 'PATCH',
    dados: { papel },
  })

export const alterarSituacao = (id, ativo) =>
  requisicao(`/admin/usuarios/${id}/ativo`, {
    method: 'PATCH',
    dados: { ativo },
  })

export const excluirConta = (id) =>
  requisicao(`/admin/usuarios/${id}`, { method: 'DELETE' })

export const listarDisciplinas = (signal) =>
  requisicao('/admin/disciplinas', { signal })

export const criarDisciplina = (nome, periodoLetivo) =>
  requisicao('/admin/disciplinas', {
    method: 'POST',
    dados: { nome, periodoLetivo },
  })

export const definirRepresentantes = (id, representanteIds) =>
  requisicao(`/admin/disciplinas/${id}/representantes`, {
    method: 'PUT',
    dados: { representanteIds },
  })

export const editarDisciplina = (id, nome, periodoLetivo) =>
  requisicao(`/admin/disciplinas/${id}`, {
    method: 'PUT',
    dados: { nome, periodoLetivo },
  })
