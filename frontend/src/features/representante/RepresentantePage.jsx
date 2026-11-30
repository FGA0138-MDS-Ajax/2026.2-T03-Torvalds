import { Link } from 'react-router'
import { useSessao } from '../auth/useSessao'
import { useRequisicao } from '../../shared/hooks/useRequisicao'
import { listarDisciplinasOficiais } from './representanteApi'
import './RepresentantePage.css'

/**
 * Tela inicial do Representante Escolar (US11, #217): as turmas que o
 * Administrador lhe deu.
 */
export default function RepresentantePage() {
  const { perfil } = useSessao()
  const { dados, erro, carregando, tentarNovamente } = useRequisicao(
    listarDisciplinasOficiais,
  )

  return (
    <section className="representante">
      <h1>Olá, {perfil.nome}</h1>
      <p className="publicacao-voltar">
        Estas são as turmas que o Administrador deu a você. Abra uma para
        publicar atividades e materiais e matricular os alunos.
      </p>

      {carregando && <p role="status">Carregando as disciplinas…</p>}
      {erro && (
        <div className="publicacao-erro" role="alert">
          <p>{erro.message || 'Não foi possível carregar as disciplinas.'}</p>
          <button type="button" onClick={tentarNovamente}>
            Tentar novamente
          </button>
        </div>
      )}
      {dados && dados.length === 0 && (
        <p className="representante-caixa">
          Você ainda não cuida de nenhuma turma. Peça ao Administrador para
          incluir você numa.
        </p>
      )}
      {dados && dados.length > 0 && (
        <ul className="representante-disciplinas" aria-label="Suas turmas">
          {dados.map((disciplina) => (
            <li key={disciplina.id}>
              <Link to={`/representante/disciplinas/${disciplina.id}`}>
                <strong>{disciplina.nome}</strong>
                <span>Período {disciplina.periodoLetivo}</span>
              </Link>
            </li>
          ))}
        </ul>
      )}
    </section>
  )
}
