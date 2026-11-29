import { useEffect, useState } from 'react'
import {
  listarAlunos,
  listarAlunosCadastrados,
  matricularAluno,
  removerAluno,
} from './representanteApi'

const LIMITE_DE_RESULTADOS = 8

const descrever = (aluno) =>
  `${aluno.email}${aluno.matriculaUnB ? ` · matrícula ${aluno.matriculaUnB}` : ''}`

/**
 * Alunos da turma. O Representante matricula quem ele escolher entre os alunos
 * cadastrados (busca por nome, e-mail ou matrícula) e pode tirar um aluno: some
 * a matrícula e o progresso dele na turma.
 */
export default function AlunosDaTurma({ disciplinaId, nomeDaTurma }) {
  const [alunos, setAlunos] = useState(null)
  const [cadastrados, setCadastrados] = useState([])
  const [busca, setBusca] = useState('')
  const [erro, setErro] = useState('')
  const [aviso, setAviso] = useState('')

  useEffect(() => {
    const controller = new AbortController()
    listarAlunos(disciplinaId, controller.signal)
      .then(setAlunos)
      .catch((falha) => {
        if (falha.name !== 'AbortError') {
          setErro(falha.message || 'Não foi possível carregar os alunos.')
        }
      })
    listarAlunosCadastrados(controller.signal)
      .then(setCadastrados)
      .catch(() => {
        // Sem a lista, só não dá para adicionar alunos agora
      })
    return () => controller.abort()
  }, [disciplinaId])

  const naTurma = new Set((alunos ?? []).map((a) => a.id))
  const termo = busca.trim().toLowerCase()
  const encontrados = termo
    ? cadastrados
        .filter((a) => !naTurma.has(a.id))
        .filter((a) =>
          [a.nome, a.email, a.matriculaUnB ?? ''].some((campo) =>
            campo.toLowerCase().includes(termo),
          ),
        )
    : []

  async function adicionar(aluno) {
    try {
      const matriculado = await matricularAluno(disciplinaId, aluno.id)
      setAlunos((atual) =>
        [...(atual ?? []), matriculado].sort((a, b) =>
          a.nome.localeCompare(b.nome),
        ),
      )
      setErro('')
      setAviso(`${aluno.nome} entrou na turma.`)
    } catch (falha) {
      setErro(falha.message || 'Não foi possível matricular o aluno.')
    }
  }

  async function remover(aluno) {
    if (
      !window.confirm(
        `Tirar ${aluno.nome} de ${nomeDaTurma}? O progresso dele na turma é apagado.`,
      )
    ) {
      return
    }
    try {
      await removerAluno(disciplinaId, aluno.id)
      setAlunos((atual) => atual.filter((a) => a.id !== aluno.id))
      setErro('')
      setAviso(`${aluno.nome} saiu da turma.`)
    } catch (falha) {
      setErro(falha.message || 'Não foi possível tirar o aluno.')
    }
  }

  return (
    <section className="representante-caixa" aria-labelledby="secao-alunos">
      <h2 id="secao-alunos">
        Alunos da turma{alunos ? ` (${alunos.length})` : ''}
      </h2>

      <div className="alunos-adicionar">
        <label htmlFor="buscar-aluno">Adicionar aluno</label>
        <input
          id="buscar-aluno"
          type="search"
          value={busca}
          onChange={(e) => setBusca(e.target.value)}
          placeholder="Nome, e-mail ou matrícula"
          autoComplete="off"
          aria-describedby="buscar-aluno-ajuda"
        />
        <small id="buscar-aluno-ajuda">
          Busque entre os alunos cadastrados no cAnCHA.
        </small>
        {termo && encontrados.length === 0 && (
          <p>Nenhum aluno fora da turma com essa busca.</p>
        )}
        {encontrados.length > 0 && (
          <ul className="publicacao-lista" aria-label="Alunos encontrados">
            {encontrados.slice(0, LIMITE_DE_RESULTADOS).map((aluno) => (
              <li key={aluno.id} className="publicacao-item">
                <div>
                  <strong>{aluno.nome}</strong>
                  <span>{descrever(aluno)}</span>
                </div>
                <button
                  type="button"
                  onClick={() => adicionar(aluno)}
                  aria-label={`Adicionar ${aluno.nome} à turma`}
                >
                  Adicionar
                </button>
              </li>
            ))}
          </ul>
        )}
        {encontrados.length > LIMITE_DE_RESULTADOS && (
          <small>
            Mostrando {LIMITE_DE_RESULTADOS} de {encontrados.length}; refine a
            busca.
          </small>
        )}
      </div>

      <p className="publicacao-aviso" aria-live="polite">
        {aviso}
      </p>
      {erro && (
        <p className="publicacao-erro" role="alert">
          {erro}
        </p>
      )}
      {alunos === null && !erro && <p>Carregando os alunos…</p>}
      {alunos?.length === 0 && (
        <p>Nenhum aluno na turma ainda. Use a busca acima para adicionar.</p>
      )}
      {alunos?.length > 0 && (
        <ul className="publicacao-lista" aria-label="Alunos matriculados">
          {alunos.map((aluno) => (
            <li key={aluno.id} className="publicacao-item">
              <div>
                <strong>{aluno.nome}</strong>
                <span>{descrever(aluno)}</span>
              </div>
              <button
                type="button"
                className="publicacao-perigo"
                onClick={() => remover(aluno)}
                aria-label={`Tirar ${aluno.nome} da turma`}
              >
                Tirar da turma
              </button>
            </li>
          ))}
        </ul>
      )}
    </section>
  )
}
