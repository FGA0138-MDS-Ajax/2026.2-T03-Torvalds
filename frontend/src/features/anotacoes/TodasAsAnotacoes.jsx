import { listarTodasAnotacoes } from '../disciplinas/anotacoesApi'
import {
  Carregando,
  ErroCarregamento,
  EstadoVazio,
} from '../../shared/components/Estados'
import { useRequisicao } from '../../shared/hooks/useRequisicao'
import TextoFormatado from './TextoFormatado'
import { formatarDataHora } from './dataHora'

const contem = (anotacao, busca) =>
  `${anotacao.titulo} ${anotacao.texto} ${anotacao.disciplinaNome ?? ''}`
    .toLocaleLowerCase('pt-BR')
    .includes(busca.trim().toLocaleLowerCase('pt-BR'))

/**
 * Anotações de todas as matérias juntas (GET /anotacoes), cada uma com o nome
 * da matéria. Para criar, editar ou excluir, o aluno abre a matéria.
 */
export default function TodasAsAnotacoes({ busca, aoAbrirMateria }) {
  const { dados, erro, carregando, tentarNovamente } =
    useRequisicao(listarTodasAnotacoes)

  if (carregando) return <Carregando mensagem="Carregando anotações…" />

  if (erro) {
    return (
      <ErroCarregamento
        titulo="Não foi possível carregar as anotações"
        mensagem={erro.message}
        aoTentarNovamente={tentarNovamente}
      />
    )
  }

  if (dados.length === 0) {
    return <EstadoVazio mensagem="Nenhuma anotação ainda." />
  }

  const visiveis = dados.filter(
    (anotacao) => !busca.trim() || contem(anotacao, busca),
  )

  return (
    <div className="anot-caderno">
      <p className="anot-dica">
        Para criar, editar ou excluir, abra a matéria da anotação.
      </p>
      {visiveis.length === 0 ? (
        <p className="anot-vazio">
          Nenhuma anotação encontrada para essa busca.
        </p>
      ) : (
        <ul className="anot-lista" aria-label="Anotações de todas as matérias">
          {visiveis.map((anotacao) => {
            const data = formatarDataHora(anotacao.criadaEm)

            return (
              <li key={anotacao.id} className="anot-item anot-item-aberto">
                <h3 className="anot-item-titulo">
                  <span className="anot-item-nome">{anotacao.titulo}</span>
                </h3>
                <div className="anot-conteudo">
                  <button
                    type="button"
                    className="anot-materia"
                    onClick={() => aoAbrirMateria(anotacao.disciplinaId)}
                    aria-label={`Abrir ${anotacao.disciplinaNome}`}
                  >
                    {anotacao.disciplinaNome}
                  </button>
                  {data && <time dateTime={anotacao.criadaEm}>{data}</time>}
                  <div className="anot-texto">
                    <TextoFormatado texto={anotacao.texto} />
                  </div>
                </div>
              </li>
            )
          })}
        </ul>
      )}
    </div>
  )
}
