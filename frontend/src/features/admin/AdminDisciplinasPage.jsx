import { useEffect, useState } from 'react'
import { REPRESENTANTE } from '../../shared/auth/perfis'
import {
  criarDisciplina,
  definirRepresentantes,
  editarDisciplina,
  listarContas,
  listarDisciplinas,
} from './adminApi'
import './Admin.css'

const PERIODO = /^\d{4}\.[12]$/

function validar(nome, periodo) {
  if (!nome.trim()) return 'Informe o nome da disciplina.'
  if (!PERIODO.test(periodo.trim())) {
    return 'Informe o período no formato 2027.1 ou 2027.2.'
  }
  return ''
}

const ordenar = (lista) =>
  [...lista].sort(
    (a, b) =>
      a.periodoLetivo.localeCompare(b.periodoLetivo) ||
      a.nome.localeCompare(b.nome),
  )

/** Escolha dos Representantes de uma turma, entre as contas de Representante. */
function RepresentantesDaTurma({ disciplina, opcoes, aoSalvar, aoCancelar }) {
  const [marcados, setMarcados] = useState(
    () => new Set((disciplina.representantes ?? []).map((r) => r.id)),
  )

  function alternar(id) {
    setMarcados((atual) => {
      const novo = new Set(atual)
      if (novo.has(id)) novo.delete(id)
      else novo.add(id)
      return novo
    })
  }

  return (
    <form
      className="admin-representantes"
      onSubmit={(evento) => {
        evento.preventDefault()
        aoSalvar([...marcados])
      }}
    >
      <fieldset>
        <legend>Representantes de {disciplina.nome}</legend>
        {opcoes.length === 0 ? (
          <p>
            Nenhuma conta de Representante ativa. Mude o perfil de alguém em
            Contas.
          </p>
        ) : (
          opcoes.map((conta) => (
            <label key={conta.id}>
              <input
                type="checkbox"
                checked={marcados.has(conta.id)}
                onChange={() => alternar(conta.id)}
              />
              {conta.nome} ({conta.email})
            </label>
          ))
        )}
      </fieldset>
      <div className="admin-item-acoes">
        <button type="submit">Salvar representantes</button>
        <button type="button" onClick={aoCancelar}>
          Cancelar
        </button>
      </div>
    </form>
  )
}

/**
 * Turmas criadas pelo Administrador (US12, #221). Ele escolhe os
 * Representantes de cada uma, e são eles que matriculam os alunos.
 */
export default function AdminDisciplinasPage() {
  const [disciplinas, setDisciplinas] = useState(null)
  const [representantes, setRepresentantes] = useState([])
  const [erro, setErro] = useState('')
  const [aviso, setAviso] = useState('')
  const [editando, setEditando] = useState(null)
  const [escolhendo, setEscolhendo] = useState(null)

  useEffect(() => {
    const controller = new AbortController()
    listarDisciplinas(controller.signal)
      .then((lista) => setDisciplinas(ordenar(lista)))
      .catch((falha) => {
        if (falha.name !== 'AbortError') {
          setErro(falha.message || 'Não foi possível carregar as disciplinas.')
        }
      })
    listarContas(controller.signal)
      .then((contas) =>
        setRepresentantes(
          contas.filter((c) => c.papel === REPRESENTANTE && c.ativo),
        ),
      )
      .catch(() => {
        // Sem a lista, a turma só não oferece representantes para escolher
      })
    return () => controller.abort()
  }, [])

  const trocar = (salva) =>
    setDisciplinas((atuais) =>
      ordenar(atuais.map((d) => (d.id === salva.id ? salva : d))),
    )

  async function salvarRepresentantes(disciplina, ids) {
    try {
      const salva = await definirRepresentantes(disciplina.id, ids)
      trocar(salva)
      setEscolhendo(null)
      setErro('')
      setAviso(`Representantes de ${salva.nome} salvos.`)
    } catch (falha) {
      setErro(falha.message || 'Não foi possível salvar os representantes.')
    }
  }

  async function criar(evento) {
    evento.preventDefault()
    const formulario = evento.currentTarget
    const dados = new FormData(formulario)
    const nome = String(dados.get('nome'))
    const periodo = String(dados.get('periodo'))
    const problema = validar(nome, periodo)
    setAviso('')
    if (problema) {
      setErro(problema)
      return
    }
    try {
      const criada = await criarDisciplina(nome.trim(), periodo.trim())
      setDisciplinas((atuais) => ordenar([...(atuais ?? []), criada]))
      setErro('')
      setAviso(
        `Disciplina ${criada.nome} criada. Escolha os representantes dela.`,
      )
      formulario.reset()
    } catch (falha) {
      setErro(falha.message || 'Não foi possível criar a disciplina.')
    }
  }

  async function salvar(evento) {
    evento.preventDefault()
    const problema = validar(editando.nome, editando.periodoLetivo)
    setAviso('')
    if (problema) {
      setErro(problema)
      return
    }
    try {
      const salva = await editarDisciplina(
        editando.id,
        editando.nome.trim(),
        editando.periodoLetivo.trim(),
      )
      trocar(salva)
      setEditando(null)
      setErro('')
      setAviso(`Disciplina ${salva.nome} salva.`)
    } catch (falha) {
      setErro(falha.message || 'Não foi possível salvar a disciplina.')
    }
  }

  return (
    <section className="admin">
      <h1>Disciplinas</h1>
      <p className="admin-ajuda">
        Crie as turmas e escolha os Representantes de cada uma. Eles publicam os
        conteúdos e matriculam os alunos.
      </p>

      <form className="admin-form" onSubmit={criar} noValidate>
        <h2>Nova disciplina</h2>
        <label htmlFor="nova-nome">Nome</label>
        <input id="nova-nome" name="nome" maxLength={120} required />
        <label htmlFor="nova-periodo">Período letivo</label>
        <input
          id="nova-periodo"
          name="periodo"
          placeholder="2027.1"
          inputMode="decimal"
          maxLength={6}
          required
        />
        <button type="submit">Criar disciplina</button>
      </form>

      <p className="admin-aviso" role="status">
        {aviso}
      </p>
      {erro && (
        <p className="admin-erro" role="alert">
          {erro}
        </p>
      )}

      {disciplinas === null && !erro && <p>Carregando as disciplinas…</p>}

      {disciplinas && (
        <ul className="admin-lista" aria-label="Disciplinas oficiais">
          {disciplinas.map((disciplina) =>
            editando?.id === disciplina.id ? (
              <li key={disciplina.id} className="admin-item">
                <form className="admin-form-linha" onSubmit={salvar} noValidate>
                  <label htmlFor={`nome-${disciplina.id}`}>Nome</label>
                  <input
                    id={`nome-${disciplina.id}`}
                    value={editando.nome}
                    maxLength={120}
                    onChange={(e) =>
                      setEditando({ ...editando, nome: e.target.value })
                    }
                  />
                  <label htmlFor={`periodo-${disciplina.id}`}>Período</label>
                  <input
                    id={`periodo-${disciplina.id}`}
                    value={editando.periodoLetivo}
                    maxLength={6}
                    onChange={(e) =>
                      setEditando({
                        ...editando,
                        periodoLetivo: e.target.value,
                      })
                    }
                  />
                  <button type="submit">Salvar</button>
                  <button type="button" onClick={() => setEditando(null)}>
                    Cancelar
                  </button>
                </form>
              </li>
            ) : (
              <li key={disciplina.id} className="admin-item admin-turma">
                <div className="admin-item-dados">
                  <strong>{disciplina.nome}</strong>
                  <span>{disciplina.periodoLetivo}</span>
                  <span>
                    Representantes:{' '}
                    {disciplina.representantes?.length
                      ? disciplina.representantes.map((r) => r.nome).join(', ')
                      : 'nenhum'}
                  </span>
                </div>
                <div className="admin-item-acoes">
                  <button
                    type="button"
                    onClick={() => {
                      setEditando({ ...disciplina })
                      setEscolhendo(null)
                      setAviso('')
                      setErro('')
                    }}
                    aria-label={`Editar ${disciplina.nome}`}
                  >
                    Editar
                  </button>
                  <button
                    type="button"
                    onClick={() => {
                      setEscolhendo(disciplina.id)
                      setEditando(null)
                      setAviso('')
                    }}
                    aria-label={`Escolher os representantes de ${disciplina.nome}`}
                  >
                    Representantes
                  </button>
                </div>
                {escolhendo === disciplina.id && (
                  <RepresentantesDaTurma
                    disciplina={disciplina}
                    opcoes={representantes}
                    aoSalvar={(ids) => salvarRepresentantes(disciplina, ids)}
                    aoCancelar={() => setEscolhendo(null)}
                  />
                )}
              </li>
            ),
          )}
        </ul>
      )}
    </section>
  )
}
