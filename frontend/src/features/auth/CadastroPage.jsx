import { useState } from 'react'
import { useLocation, useNavigate } from 'react-router'
import BotaoMostrarSenha from './BotaoMostrarSenha'
import LinkFolha from './LinkFolha'
import ilustracao from '../../assets/cadastro-ilustracao.png'
import './LoginPage.css'
import './CadastroPage.css'
import { cadastrar } from './authApi'
import {
  mensagemDeCadastroDuplicado,
  validarCadastro,
} from './validacaoCadastro'
import { capitalizarNome } from './nomeDoUsuario'
import { marcarTutorialPendente } from '../../shared/layout/tutorialPassos'

// O perfil Administrador não é escolhido no cadastro: é concedido por outro
// Administrador (US13a, #222).
const PERFIS = [
  {
    valor: 'ALUNO',
    rotulo: 'Aluno',
    descricao: 'Organizo minhas matérias, entregas e agenda.',
  },
  {
    valor: 'REPRESENTANTE_ESCOLAR',
    rotulo: 'Representante escolar',
    descricao: 'Publico conteúdos e avisos para a turma.',
  },
]

const DIFERENCIAIS = [
  ['Avisos de prazo', 'Veja o que vence antes de virar urgência.'],
  ['Anotações por matéria', 'Cada disciplina com o seu caderno.'],
  ['Tarefas na sua agenda', 'Entregas e estudos no mesmo calendário.'],
  ['Conteúdo do professor', 'Materiais e avisos junto das suas matérias.'],
]

function Campo({
  id,
  rotulo,
  tipo = 'text',
  autoComplete,
  icone,
  obrigatorio = true,
  ajuda,
  acao,
  ...extras
}) {
  return (
    <div className="login-campo">
      <label className="login-rotulo" htmlFor={id}>
        {rotulo}
      </label>
      <div className="login-field">
        <span className="login-field-icon" aria-hidden="true">
          {icone}
        </span>
        <input
          id={id}
          name={id}
          type={tipo}
          autoComplete={autoComplete}
          required={obrigatorio}
          aria-describedby={ajuda ? `${id}-ajuda` : undefined}
          {...extras}
        />
        {acao}
      </div>
      {ajuda && (
        <small id={`${id}-ajuda`} className="login-ajuda">
          {ajuda}
        </small>
      )}
    </div>
  )
}

const iconeSvg = (children) => (
  <svg
    viewBox="0 0 24 24"
    fill="none"
    stroke="currentColor"
    strokeWidth="1.5"
    aria-hidden="true"
  >
    {children}
  </svg>
)

const ICONE_PESSOA = iconeSvg(
  <>
    <circle cx="12" cy="8" r="4" />
    <path d="M4 21c0-4 4-6 8-6s8 2 8 6" />
  </>,
)
const ICONE_EMAIL = iconeSvg(
  <>
    <rect x="3" y="5" width="18" height="14" rx="2" />
    <path d="m3 7 9 6 9-6" />
  </>,
)
const ICONE_MATRICULA = iconeSvg(
  <>
    <rect x="3" y="5" width="18" height="14" rx="2" />
    <circle cx="9" cy="11" r="2" />
    <path d="M6 16c0-1.5 1.5-2.5 3-2.5s3 1 3 2.5M15 10h3M15 13h3" />
  </>,
)
const ICONE_SENHA = iconeSvg(
  <>
    <rect x="5" y="10" width="14" height="11" rx="2" />
    <path d="M8 10V7a4 4 0 0 1 8 0v3" />
  </>,
)

export default function CadastroPage() {
  const navegar = useNavigate()
  const { state } = useLocation()
  const [carregando, setCarregando] = useState(false)
  const [erro, setErro] = useState('')
  const [mostrarSenha, setMostrarSenha] = useState(false)
  const [mostrarConfirmacao, setMostrarConfirmacao] = useState(false)
  const [papel, setPapel] = useState('ALUNO')
  const ehAluno = papel === 'ALUNO'

  async function enviar(event) {
    event.preventDefault()
    if (carregando) return

    const dados = new FormData(event.currentTarget)
    const valores = {
      nome: String(dados.get('nome')),
      email: String(dados.get('email')),
      matricula: ehAluno ? String(dados.get('matricula') ?? '').trim() : '',
      senha: String(dados.get('senha')),
      confirmacao: String(dados.get('confirmacao')),
    }

    const problema = validarCadastro(valores)
    if (problema) {
      setErro(problema)
      return
    }

    setErro('')
    setCarregando(true)

    try {
      await cadastrar(
        capitalizarNome(valores.nome),
        valores.email.trim().toLowerCase(),
        valores.senha,
        valores.confirmacao,
        valores.matricula,
        papel,
      )
      marcarTutorialPendente()
      navegar('/login', {
        state: { cadastrado: true, email: valores.email.trim() },
      })
    } catch (falha) {
      if (falha.status === 404 || falha.status === 405) {
        setErro('O cadastro ainda não está disponível no servidor.')
      } else if (falha.status === 409) {
        setErro(mensagemDeCadastroDuplicado(falha.message))
      } else {
        setErro(falha.message || 'Não foi possível cadastrar. Tente novamente.')
      }
    } finally {
      setCarregando(false)
    }
  }

  return (
    <main className="login-page cadastro-page">
      <div className="login-book cadastro-book">
        <section className="cadastro-esquerda">
          <img
            className="cadastro-ilustracao"
            src={ilustracao}
            alt="cAnCHA — Seu caderno, agora digital! Grupo de amigos estudando juntos no notebook."
          />

          <div className="login-card cadastro-card">
            <header className="login-heading">
              <h1 id="cadastro-titulo">Criar conta</h1>
              <p>
                Cadastre os dados abaixo para começar sua jornada no cAnCHA.
              </p>
            </header>

            <form
              className="login-form cadastro-form"
              onSubmit={enviar}
              aria-labelledby="cadastro-titulo"
              aria-busy={carregando}
              noValidate
            >
              <div className="cadastro-linha-cheia">
                <Campo
                  id="nome"
                  rotulo="Nome completo"
                  autoComplete="name"
                  autoCapitalize="words"
                  onBlur={(evento) => {
                    evento.target.value = capitalizarNome(evento.target.value)
                  }}
                  placeholder="Como você se chama"
                  autoFocus
                  icone={ICONE_PESSOA}
                />
              </div>
              <div className="cadastro-linha-cheia">
                <Campo
                  id="email"
                  rotulo="E-mail"
                  tipo="email"
                  autoComplete="email"
                  defaultValue={state?.email ?? ''}
                  autoCapitalize="none"
                  autoCorrect="off"
                  spellCheck={false}
                  placeholder="nome@email.com"
                  icone={ICONE_EMAIL}
                />
              </div>
              <fieldset className="cadastro-perfil cadastro-linha-cheia">
                <legend className="login-rotulo">Perfil</legend>
                {PERFIS.map((perfil) => (
                  <label
                    key={perfil.valor}
                    className="cadastro-perfil-opcao"
                    htmlFor={`perfil-${perfil.valor}`}
                  >
                    <input
                      id={`perfil-${perfil.valor}`}
                      type="radio"
                      name="papel"
                      value={perfil.valor}
                      checked={papel === perfil.valor}
                      onChange={() => setPapel(perfil.valor)}
                      aria-describedby={`perfil-${perfil.valor}-descricao`}
                    />
                    <span>
                      <strong>{perfil.rotulo}</strong>
                      <small id={`perfil-${perfil.valor}-descricao`}>
                        {perfil.descricao}
                      </small>
                    </span>
                  </label>
                ))}
              </fieldset>
              {ehAluno && (
                <div className="cadastro-linha-cheia">
                  <Campo
                    id="matricula"
                    rotulo="Matrícula UnB (opcional)"
                    autoComplete="off"
                    icone={ICONE_MATRICULA}
                    obrigatorio={false}
                    inputMode="numeric"
                    maxLength={9}
                    placeholder="9 dígitos"
                    ajuda="Só números. Você pode preencher depois."
                  />
                </div>
              )}
              <Campo
                id="senha"
                rotulo="Senha"
                tipo={mostrarSenha ? 'text' : 'password'}
                autoComplete="new-password"
                placeholder="Mínimo de 8 caracteres"
                icone={ICONE_SENHA}
                acao={
                  <BotaoMostrarSenha
                    campo="senha"
                    rotulo="Mostrar senha"
                    mostrando={mostrarSenha}
                    onAlternar={() => setMostrarSenha(!mostrarSenha)}
                  />
                }
              />
              <Campo
                id="confirmacao"
                rotulo="Confirmar senha"
                tipo={mostrarConfirmacao ? 'text' : 'password'}
                autoComplete="new-password"
                placeholder="Repita a senha"
                icone={ICONE_SENHA}
                acao={
                  <BotaoMostrarSenha
                    campo="confirmacao"
                    rotulo="Mostrar confirmação da senha"
                    mostrando={mostrarConfirmacao}
                    onAlternar={() =>
                      setMostrarConfirmacao(!mostrarConfirmacao)
                    }
                  />
                }
              />

              {erro && (
                <p className="login-error cadastro-linha-cheia" role="alert">
                  {erro}
                </p>
              )}

              <button
                className="login-submit cadastro-enviar"
                type="submit"
                disabled={carregando}
              >
                {carregando ? 'Cadastrando…' : 'Cadastrar'}
              </button>

              <p className="cadastro-entrar cadastro-linha-cheia">
                Já tem uma conta? <LinkFolha to="/login">Entrar</LinkFolha>
              </p>
            </form>
          </div>
        </section>

        <div className="login-binding" aria-hidden="true">
          {Array.from({ length: 10 }, (_, index) => (
            <span key={index} />
          ))}
        </div>

        <aside className="cadastro-info" aria-label="Sobre o cAnCHA">
          <h2>O que é cAnCHA?</h2>
          <p>
            Uma plataforma para você organizar o semestre sem perder prazo. Suas
            matérias, entregas e agenda ficam juntas, em vez de espalhadas entre
            grupos, e-mails e anotações.
          </p>

          <h2>O que o torna diferente</h2>
          <ul>
            {DIFERENCIAIS.map(([titulo, descricao]) => (
              <li key={titulo}>
                <strong>{titulo}</strong>
                <span>{descricao}</span>
              </li>
            ))}
          </ul>

          <p className="cadastro-chamada">
            <strong>Comece agora.</strong> Crie sua conta e veja suas entregas
            organizadas.
          </p>
        </aside>
      </div>
    </main>
  )
}
