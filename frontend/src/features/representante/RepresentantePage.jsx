import { useSessao } from '../auth/useSessao'
import './RepresentantePage.css'

/**
 * Tela inicial do Representante Escolar. A publicação de entregas e materiais
 * depende do back-end da US11 (#214) e das telas da #217; por enquanto a tela
 * avisa isso, em vez de mostrar as telas do aluno, que ele não pode usar.
 */
export default function RepresentantePage() {
  const { perfil } = useSessao()

  return (
    <section className="representante">
      <h1>Olá, {perfil.nome}</h1>
      <div className="representante-caixa">
        <p>
          Você entrou como <strong>Representante escolar</strong>. Aqui você vai
          publicar entregas e materiais nas disciplinas para a turma.
        </p>
        <p className="representante-aviso" role="status">
          A publicação ainda está em construção e chega na próxima versão.
        </p>
      </div>
    </section>
  )
}
