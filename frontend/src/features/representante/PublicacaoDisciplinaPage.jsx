import { useEffect, useState } from 'react'
import { Link, useParams } from 'react-router'
import AlunosDaTurma from './AlunosDaTurma'
import FormularioPublicacao from './FormularioPublicacao'
import {
  detalharDisciplina,
  editarAtividade,
  editarMaterial,
  excluirAtividade,
  excluirMaterial,
  publicarAtividade,
  publicarMaterial,
} from './representanteApi'
import './RepresentantePage.css'

const CAMPOS_ATIVIDADE = [
  { nome: 'titulo', rotulo: 'Título', obrigatorio: true },
  {
    nome: 'tipo',
    rotulo: 'Tipo',
    tipo: 'select',
    opcoes: ['Lista', 'Trabalho', 'Prova', 'Leitura'],
    obrigatorio: true,
  },
  { nome: 'prazo', rotulo: 'Prazo', tipo: 'datetime-local', obrigatorio: true },
  { nome: 'descricao', rotulo: 'Descrição', tipo: 'textarea' },
]

const CAMPOS_MATERIAL = [
  { nome: 'titulo', rotulo: 'Título', obrigatorio: true },
  {
    nome: 'tipo',
    rotulo: 'Tipo',
    tipo: 'select',
    opcoes: [
      'Leitura',
      'Slides',
      'Vídeo',
      'Livro',
      'Documentação',
      'Ferramenta',
    ],
    obrigatorio: true,
  },
  { nome: 'urlOuArquivo', rotulo: 'Link', tipo: 'url', obrigatorio: true },
]

// O campo datetime-local usa "aaaa-mm-ddThh:mm"; a API manda os segundos.
const paraCampoDeData = (prazo) => String(prazo ?? '').slice(0, 16)
const paraApi = (valores) => ({
  ...valores,
  titulo: valores.titulo.trim(),
  ...(valores.prazo !== undefined && {
    prazo: valores.prazo.length === 16 ? `${valores.prazo}:00` : valores.prazo,
  }),
})

const formatarPrazo = (prazo) =>
  new Date(prazo).toLocaleString('pt-BR', {
    day: '2-digit',
    month: '2-digit',
    year: 'numeric',
    hour: '2-digit',
    minute: '2-digit',
  })

function Item({ item, descricao, rotuloTipo, aoEditar, aoExcluir }) {
  return (
    <li className="publicacao-item">
      <div>
        <strong>{item.titulo}</strong>
        <span>{descricao}</span>
        {!item.minha && (
          <span className="publicacao-autor">Publicado por outra pessoa</span>
        )}
      </div>
      {item.minha && (
        <div className="publicacao-botoes">
          <button
            type="button"
            onClick={aoEditar}
            aria-label={`Editar ${rotuloTipo} ${item.titulo}`}
          >
            Editar
          </button>
          <button
            type="button"
            className="publicacao-perigo"
            onClick={aoExcluir}
            aria-label={`Excluir ${rotuloTipo} ${item.titulo}`}
          >
            Excluir
          </button>
        </div>
      )}
    </li>
  )
}

/** Publicação de atividades e materiais numa disciplina (US11, #217). */
export default function PublicacaoDisciplinaPage() {
  const { id } = useParams()
  const [dados, setDados] = useState(null)
  const [erro, setErro] = useState('')
  const [aviso, setAviso] = useState('')
  const [editando, setEditando] = useState(null)
  const [novo, setNovo] = useState(null)

  useEffect(() => {
    const controller = new AbortController()
    detalharDisciplina(id, controller.signal)
      .then(setDados)
      .catch((falha) => {
        if (falha.name !== 'AbortError') {
          setErro(falha.message || 'Não foi possível carregar a disciplina.')
        }
      })
    return () => controller.abort()
  }, [id])

  const chave = (tipo) => (tipo === 'atividade' ? 'atividades' : 'materiais')

  async function salvar(tipo, valores, existente) {
    const corpo = paraApi(valores)
    const resultado =
      tipo === 'atividade'
        ? existente
          ? await editarAtividade(existente.id, corpo)
          : await publicarAtividade(id, corpo)
        : existente
          ? await editarMaterial(existente.id, corpo)
          : await publicarMaterial(id, corpo)
    setDados((atual) => ({
      ...atual,
      [chave(tipo)]: existente
        ? atual[chave(tipo)].map((i) => (i.id === resultado.id ? resultado : i))
        : [...atual[chave(tipo)], resultado],
    }))
    setEditando(null)
    setNovo(null)
    setErro('')
    const feminino = tipo === 'atividade'
    setAviso(
      `${feminino ? 'Atividade' : 'Material'} “${resultado.titulo}” ${
        existente ? 'salv' : 'publicad'
      }${feminino ? 'a' : 'o'}.`,
    )
  }

  async function excluir(tipo, item) {
    if (!window.confirm(`Excluir “${item.titulo}”? Os alunos deixam de ver.`)) {
      return
    }
    try {
      await (tipo === 'atividade'
        ? excluirAtividade(item.id)
        : excluirMaterial(item.id))
      setDados((atual) => ({
        ...atual,
        [chave(tipo)]: atual[chave(tipo)].filter((i) => i.id !== item.id),
      }))
      setErro('')
      setAviso(
        `${tipo === 'atividade' ? 'Atividade' : 'Material'} “${item.titulo}” ${
          tipo === 'atividade' ? 'excluída' : 'excluído'
        }.`,
      )
    } catch (falha) {
      setErro(falha.message || 'Não foi possível excluir.')
    }
  }

  if (!dados) {
    return erro ? (
      <section className="representante">
        <p className="publicacao-erro" role="alert">
          {erro}
        </p>
        <Link to="/representante">Voltar às disciplinas</Link>
      </section>
    ) : (
      <p role="status">Carregando a disciplina…</p>
    )
  }

  function secao(tipo, titulo, campos, descrever) {
    const itens = dados[chave(tipo)]
    const rotuloTipo = tipo === 'atividade' ? 'a atividade' : 'o material'
    return (
      <section
        className="representante-caixa"
        aria-labelledby={`secao-${tipo}`}
      >
        <div className="publicacao-topo">
          <h2 id={`secao-${tipo}`}>{titulo}</h2>
          {novo !== tipo && (
            <button
              type="button"
              onClick={() => {
                setNovo(tipo)
                setEditando(null)
                setAviso('')
              }}
            >
              {tipo === 'atividade' ? 'Nova atividade' : 'Novo material'}
            </button>
          )}
        </div>
        {novo === tipo && (
          <FormularioPublicacao
            id={`novo-${tipo}`}
            titulo={tipo === 'atividade' ? 'Nova atividade' : 'Novo material'}
            campos={campos}
            rotuloEnviar="Publicar"
            aoEnviar={(valores) => salvar(tipo, valores)}
            aoCancelar={() => setNovo(null)}
          />
        )}
        {itens.length === 0 ? (
          <p>Nada publicado ainda.</p>
        ) : (
          <ul className="publicacao-lista">
            {itens.map((item) =>
              editando?.tipo === tipo && editando.item.id === item.id ? (
                <li key={item.id}>
                  <FormularioPublicacao
                    id={`editar-${tipo}-${item.id}`}
                    titulo={`Editar “${item.titulo}”`}
                    campos={campos}
                    inicial={{
                      ...item,
                      prazo: paraCampoDeData(item.prazo),
                      descricao: item.descricao ?? '',
                    }}
                    rotuloEnviar="Salvar"
                    aoEnviar={(valores) => salvar(tipo, valores, item)}
                    aoCancelar={() => setEditando(null)}
                  />
                </li>
              ) : (
                <Item
                  key={item.id}
                  item={item}
                  descricao={descrever(item)}
                  rotuloTipo={rotuloTipo}
                  aoEditar={() => {
                    setEditando({ tipo, item })
                    setNovo(null)
                    setAviso('')
                  }}
                  aoExcluir={() => excluir(tipo, item)}
                />
              ),
            )}
          </ul>
        )}
      </section>
    )
  }

  return (
    <section className="representante">
      <h1>{dados.nome}</h1>
      <p className="publicacao-voltar">
        <Link to="/representante">← Voltar às disciplinas</Link> · Período{' '}
        {dados.periodoLetivo}
      </p>
      <p className="publicacao-aviso" role="status">
        {aviso}
      </p>
      {erro && (
        <p className="publicacao-erro" role="alert">
          {erro}
        </p>
      )}
      <div className="publicacao-grade">
        {secao(
          'atividade',
          'Atividades',
          CAMPOS_ATIVIDADE,
          (a) => `${a.tipo} · prazo ${formatarPrazo(a.prazo)}`,
        )}
        <AlunosDaTurma disciplinaId={id} nomeDaTurma={dados.nome} />
        {secao('material', 'Materiais', CAMPOS_MATERIAL, (m) => (
          <>
            {m.tipo} ·{' '}
            <a href={m.urlOuArquivo} target="_blank" rel="noreferrer">
              abrir link<span className="sr-only"> (abre em nova aba)</span>
            </a>
          </>
        ))}
      </div>
    </section>
  )
}
