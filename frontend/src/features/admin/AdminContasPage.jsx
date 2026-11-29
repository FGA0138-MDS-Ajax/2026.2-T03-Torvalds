import { useEffect, useState } from 'react'
import { useSessao } from '../auth/useSessao'
import {
  ADMINISTRADOR,
  ALUNO,
  NOME_DO_PERFIL,
  REPRESENTANTE,
} from '../../shared/auth/perfis'
import {
  alterarPerfil,
  alterarSituacao,
  excluirConta,
  listarContas,
} from './adminApi'
import './Admin.css'

const PERFIS = [ALUNO, REPRESENTANTE, ADMINISTRADOR]

/** Gerenciamento de contas do Administrador (US12, #221). */
export default function AdminContasPage() {
  const { perfil } = useSessao()
  const [contas, setContas] = useState(null)
  const [erro, setErro] = useState('')
  const [aviso, setAviso] = useState('')
  const [ocupada, setOcupada] = useState(null)

  useEffect(() => {
    const controller = new AbortController()
    listarContas(controller.signal)
      .then(setContas)
      .catch((falha) => {
        if (falha.name !== 'AbortError') {
          setErro(falha.message || 'Não foi possível carregar as contas.')
        }
      })
    return () => controller.abort()
  }, [])

  async function executar(conta, acao, sucesso) {
    setOcupada(conta.id)
    setAviso('')
    setErro('')
    try {
      const resultado = await acao()
      setContas((atuais) =>
        resultado
          ? atuais.map((c) => (c.id === conta.id ? resultado : c))
          : atuais.filter((c) => c.id !== conta.id),
      )
      setAviso(sucesso)
    } catch (falha) {
      setErro(falha.message || 'Não foi possível concluir a ação.')
    } finally {
      setOcupada(null)
    }
  }

  function mudarPerfil(conta, papel) {
    if (papel === conta.papel) return
    if (
      conta.papel === ALUNO &&
      !window.confirm(
        `${conta.nome} deixará de ser Aluno e perderá matrícula, disciplinas, progresso e anotações. Continuar?`,
      )
    ) {
      return
    }
    executar(
      conta,
      () => alterarPerfil(conta.id, papel),
      `${conta.nome} agora é ${NOME_DO_PERFIL[papel]}.`,
    )
  }

  function mudarSituacao(conta) {
    executar(
      conta,
      () => alterarSituacao(conta.id, !conta.ativo),
      `Conta de ${conta.nome} ${conta.ativo ? 'desativada' : 'reativada'}.`,
    )
  }

  function excluir(conta) {
    if (
      !window.confirm(
        `Excluir a conta de ${conta.nome} (${conta.email})? Esta ação não pode ser desfeita.`,
      )
    ) {
      return
    }
    executar(
      conta,
      async () => {
        await excluirConta(conta.id)
        return null
      },
      `Conta de ${conta.nome} excluída.`,
    )
  }

  return (
    <section className="admin">
      <h1>Contas</h1>

      <p className="admin-aviso" role="status">
        {aviso}
      </p>
      {erro && (
        <p className="admin-erro" role="alert">
          {erro}
        </p>
      )}

      {contas === null && !erro && <p>Carregando as contas…</p>}

      {contas && (
        <ul className="admin-lista" aria-label="Contas cadastradas">
          {contas.map((conta) => {
            const propria = conta.id === perfil.id
            const idPerfil = `perfil-conta-${conta.id}`
            return (
              <li
                key={conta.id}
                className={`admin-item ${conta.ativo ? '' : 'admin-item-inativa'}`}
                aria-busy={ocupada === conta.id}
              >
                <div className="admin-item-dados">
                  <strong>
                    {conta.nome}
                    {propria && ' (você)'}
                  </strong>
                  <span>{conta.email}</span>
                  {conta.matriculaUnB && (
                    <span>Matrícula {conta.matriculaUnB}</span>
                  )}
                  <span
                    className={`admin-situacao ${conta.ativo ? 'ativa' : 'inativa'}`}
                  >
                    {conta.ativo ? 'Ativa' : 'Desativada'}
                  </span>
                </div>

                <div className="admin-item-acoes">
                  <label htmlFor={idPerfil}>Perfil</label>
                  <select
                    id={idPerfil}
                    value={conta.papel}
                    disabled={propria || ocupada === conta.id}
                    onChange={(evento) =>
                      mudarPerfil(conta, evento.target.value)
                    }
                  >
                    {PERFIS.map((papel) => (
                      <option key={papel} value={papel}>
                        {NOME_DO_PERFIL[papel]}
                      </option>
                    ))}
                  </select>
                  <button
                    type="button"
                    disabled={propria || ocupada === conta.id}
                    onClick={() => mudarSituacao(conta)}
                    aria-label={`${conta.ativo ? 'Desativar' : 'Reativar'} a conta de ${conta.nome}`}
                  >
                    {conta.ativo ? 'Desativar' : 'Reativar'}
                  </button>
                  <button
                    type="button"
                    className="admin-perigo"
                    disabled={propria || ocupada === conta.id}
                    onClick={() => excluir(conta)}
                    aria-label={`Excluir a conta de ${conta.nome}`}
                  >
                    Excluir
                  </button>
                </div>
              </li>
            )
          })}
        </ul>
      )}
    </section>
  )
}
