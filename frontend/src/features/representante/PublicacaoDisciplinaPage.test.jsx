// @vitest-environment jsdom
import { afterEach, describe, expect, it, vi } from 'vitest'
import {
  cleanup,
  fireEvent,
  render,
  screen,
  within,
} from '@testing-library/react'
import '@testing-library/jest-dom/vitest'
import { MemoryRouter, Route, Routes } from 'react-router'
import PublicacaoDisciplinaPage from './PublicacaoDisciplinaPage'

afterEach(() => {
  cleanup()
  vi.unstubAllGlobals()
  vi.restoreAllMocks()
})

function json(corpo, status = 200) {
  return new Response(corpo === null ? '' : JSON.stringify(corpo), {
    status,
    headers: { 'Content-Type': 'application/json' },
  })
}

// Responde conforme o método e o caminho; o que não estiver na tabela é 404.
function api(rotas) {
  const chamadas = []
  vi.stubGlobal(
    'fetch',
    vi.fn(async (url, opcoes = {}) => {
      const caminho = new URL(String(url)).pathname
      const metodo = opcoes.method ?? 'GET'
      const corpo = opcoes.body ? JSON.parse(opcoes.body) : undefined
      chamadas.push({ metodo, caminho, corpo })
      const resposta = rotas[`${metodo} ${caminho}`]
      if (!resposta) return json({ mensagem: 'Não encontrado.' }, 404)
      return typeof resposta === 'function' ? resposta(corpo) : resposta()
    }),
  )
  return chamadas
}

const DISCIPLINA = {
  id: 3,
  nome: 'Compiladores',
  periodoLetivo: '2026.2',
  atividades: [
    {
      id: 10,
      titulo: 'Lista 1',
      descricao: null,
      tipo: 'Lista',
      prazo: '2099-12-10T23:59:00',
      minha: true,
    },
    {
      id: 11,
      titulo: 'Prova 1',
      descricao: null,
      tipo: 'Prova',
      prazo: '2099-12-12T10:00:00',
      minha: false,
    },
  ],
  materiais: [
    {
      id: 20,
      titulo: 'ANTLR',
      tipo: 'Ferramenta',
      urlOuArquivo: 'https://www.antlr.org/',
      dataPublicacao: '2026-11-20',
      minha: false,
    },
  ],
}

const ALUNOS = [
  {
    id: 41,
    nome: 'Ana Aluna',
    email: 'ana@cancha.test',
    matriculaUnB: '260000001',
    dataMatricula: '2026-11-20',
  },
]

const CADASTRADOS = [
  ALUNOS[0],
  {
    id: 42,
    nome: 'Bruno Lima',
    email: 'bruno@cancha.test',
    matriculaUnB: '260000042',
  },
  {
    id: 43,
    nome: 'Carla Dias',
    email: 'carla@cancha.test',
    matriculaUnB: null,
  },
]

function abrir(rotas = {}) {
  const chamadas = api({
    'GET /representante/disciplinas/3': () => json(DISCIPLINA),
    'GET /representante/disciplinas/3/alunos': () => json(ALUNOS),
    'GET /representante/alunos': () => json(CADASTRADOS),
    ...rotas,
  })
  render(
    <MemoryRouter initialEntries={['/representante/disciplinas/3']}>
      <Routes>
        <Route
          path="/representante/disciplinas/:id"
          element={<PublicacaoDisciplinaPage />}
        />
      </Routes>
    </MemoryRouter>,
  )
  return chamadas
}

const secao = async (nome) =>
  within(await screen.findByRole('region', { name: nome }))

function preencher(form, valores) {
  for (const [rotulo, valor] of Object.entries(valores)) {
    fireEvent.change(form.getByLabelText(rotulo, { exact: false }), {
      target: { value: valor },
    })
  }
}

describe('PublicacaoDisciplinaPage', () => {
  it('mostra atividades e materiais, com editar e excluir só no que é do representante', async () => {
    abrir()

    const atividades = await secao('Atividades')
    expect(
      atividades.getByRole('button', { name: 'Editar a atividade Lista 1' }),
    ).toBeInTheDocument()
    expect(
      atividades.queryByRole('button', { name: /Prova 1/ }),
    ).not.toBeInTheDocument()
    expect(
      atividades.getByText('Publicado por outra pessoa'),
    ).toBeInTheDocument()

    const materiais = await secao('Materiais')
    expect(materiais.getByRole('link', { name: /abrir link/ })).toHaveAttribute(
      'target',
      '_blank',
    )
  })

  it('publica uma atividade', async () => {
    const chamadas = abrir({
      'POST /disciplinas/3/atividades': (corpo) =>
        json({ id: 12, ...corpo, minha: true }, 201),
    })
    const atividades = await secao('Atividades')

    fireEvent.click(atividades.getByRole('button', { name: 'Nova atividade' }))
    const form = within(screen.getByRole('form', { name: 'Nova atividade' }))
    preencher(form, {
      Título: ' Lista 2 ',
      Tipo: 'Lista',
      Prazo: '2099-12-20T18:30',
      Descrição: 'Capítulo 3',
    })
    fireEvent.click(form.getByRole('button', { name: 'Publicar' }))

    expect(await screen.findByRole('status')).toHaveTextContent(
      'Atividade “Lista 2” publicada.',
    )
    expect(chamadas.at(-1)).toEqual({
      metodo: 'POST',
      caminho: '/disciplinas/3/atividades',
      corpo: {
        titulo: 'Lista 2',
        tipo: 'Lista',
        prazo: '2099-12-20T18:30:00',
        descricao: 'Capítulo 3',
      },
    })
    expect((await secao('Atividades')).getByText('Lista 2')).toBeInTheDocument()
  })

  it('valida os campos obrigatórios e o link antes de enviar', async () => {
    const chamadas = abrir()
    const materiais = await secao('Materiais')

    fireEvent.click(materiais.getByRole('button', { name: 'Novo material' }))
    const form = within(screen.getByRole('form', { name: 'Novo material' }))
    fireEvent.click(form.getByRole('button', { name: 'Publicar' }))
    expect(form.getByRole('alert')).toHaveTextContent('Preencha: Título.')

    preencher(form, {
      Título: 'Slides',
      Tipo: 'Slides',
      Link: 'javascript:alert(1)',
    })
    fireEvent.click(form.getByRole('button', { name: 'Publicar' }))
    expect(form.getByRole('alert')).toHaveTextContent('http:// ou https://')
    expect(chamadas.filter((c) => c.metodo !== 'GET')).toHaveLength(0)

    fireEvent.click(form.getByRole('button', { name: 'Cancelar' }))
    expect(screen.queryByRole('form', { name: 'Novo material' })).toBeNull()
  })

  it('publica um material e mostra o erro da API', async () => {
    abrir({
      'POST /disciplinas/3/conteudos': () =>
        json({ mensagem: 'Dados inválidos.' }, 400),
    })
    const materiais = await secao('Materiais')

    fireEvent.click(materiais.getByRole('button', { name: 'Novo material' }))
    const form = within(screen.getByRole('form', { name: 'Novo material' }))
    preencher(form, {
      Título: 'Slides',
      Tipo: 'Slides',
      Link: 'https://exemplo.com/a.pdf',
    })
    fireEvent.click(form.getByRole('button', { name: 'Publicar' }))

    expect(await form.findByRole('alert')).toHaveTextContent('Dados inválidos.')
  })

  it('edita a própria atividade com os valores atuais preenchidos', async () => {
    const chamadas = abrir({
      'PUT /atividades/10': (corpo) => json({ id: 10, ...corpo, minha: true }),
    })
    const atividades = await secao('Atividades')

    fireEvent.click(
      atividades.getByRole('button', { name: 'Editar a atividade Lista 1' }),
    )
    const form = within(screen.getByRole('form', { name: 'Editar “Lista 1”' }))
    expect(form.getByLabelText('Prazo')).toHaveValue('2099-12-10T23:59')
    preencher(form, { Título: 'Lista 1 corrigida' })
    fireEvent.click(form.getByRole('button', { name: 'Salvar' }))

    expect(await screen.findByRole('status')).toHaveTextContent(
      'Atividade “Lista 1 corrigida” salva.',
    )
    expect(chamadas.at(-1).corpo).toMatchObject({
      titulo: 'Lista 1 corrigida',
      prazo: '2099-12-10T23:59:00',
    })
  })

  it('exclui a própria atividade só depois de confirmar', async () => {
    vi.spyOn(window, 'confirm')
      .mockReturnValueOnce(false)
      .mockReturnValueOnce(true)
    const chamadas = abrir({
      'DELETE /atividades/10': () => new Response(null, { status: 204 }),
    })
    const atividades = await secao('Atividades')
    const botao = atividades.getByRole('button', {
      name: 'Excluir a atividade Lista 1',
    })

    fireEvent.click(botao)
    expect(chamadas.some((c) => c.metodo === 'DELETE')).toBe(false)

    fireEvent.click(botao)
    expect(await screen.findByRole('status')).toHaveTextContent(
      'Atividade “Lista 1” excluída.',
    )
    expect(screen.queryByText('Lista 1')).toBeNull()
  })

  it('mostra o erro ao excluir', async () => {
    vi.spyOn(window, 'confirm').mockReturnValue(true)
    abrir({
      'DELETE /atividades/10': () => json({ mensagem: 'Acesso negado.' }, 403),
    })

    fireEvent.click(
      (await secao('Atividades')).getByRole('button', {
        name: 'Excluir a atividade Lista 1',
      }),
    )

    expect(await screen.findByRole('alert')).toHaveTextContent('Acesso negado.')
  })

  it('avisa quando a disciplina não carrega', async () => {
    api({})
    render(
      <MemoryRouter initialEntries={['/representante/disciplinas/9']}>
        <Routes>
          <Route
            path="/representante/disciplinas/:id"
            element={<PublicacaoDisciplinaPage />}
          />
        </Routes>
      </MemoryRouter>,
    )

    expect(await screen.findByRole('alert')).toHaveTextContent(
      'Não encontrado.',
    )
    expect(
      screen.getByRole('link', { name: 'Voltar às disciplinas' }),
    ).toBeInTheDocument()
  })

  it('busca entre os alunos cadastrados e matricula um na turma', async () => {
    const chamadas = abrir({
      'POST /representante/disciplinas/3/alunos': () =>
        json({ ...CADASTRADOS[1], dataMatricula: '2026-11-29' }, 201),
    })
    await secao('Alunos da turma (1)')

    fireEvent.change(screen.getByLabelText('Adicionar aluno'), {
      target: { value: 'ana' },
    })
    expect(
      screen.getByText('Nenhum aluno fora da turma com essa busca.'),
    ).toBeInTheDocument()

    fireEvent.change(screen.getByLabelText('Adicionar aluno'), {
      target: { value: '260000042' },
    })
    const encontrados = within(
      screen.getByRole('list', { name: 'Alunos encontrados' }),
    )
    fireEvent.click(
      encontrados.getByRole('button', { name: 'Adicionar Bruno Lima à turma' }),
    )

    expect(
      await screen.findByText('Bruno Lima entrou na turma.'),
    ).toBeInTheDocument()
    expect(await secao('Alunos da turma (2)')).toBeTruthy()
    expect(chamadas.at(-1)).toEqual({
      metodo: 'POST',
      caminho: '/representante/disciplinas/3/alunos',
      corpo: { alunoId: 42 },
    })
    expect(
      screen.queryByRole('list', { name: 'Alunos encontrados' }),
    ).toBeNull()
  })

  it('mostra o erro ao matricular', async () => {
    abrir({
      'POST /representante/disciplinas/3/alunos': () =>
        json({ mensagem: 'Carla Dias já está na turma.' }, 409),
    })
    await secao('Alunos da turma (1)')

    fireEvent.change(screen.getByLabelText('Adicionar aluno'), {
      target: { value: 'carla' },
    })
    fireEvent.click(
      screen.getByRole('button', { name: 'Adicionar Carla Dias à turma' }),
    )

    expect(await screen.findByRole('alert')).toHaveTextContent(
      'Carla Dias já está na turma.',
    )
  })

  it('lista os alunos e tira um da turma depois de confirmar', async () => {
    vi.spyOn(window, 'confirm')
      .mockReturnValueOnce(false)
      .mockReturnValueOnce(true)
    const chamadas = abrir({
      'DELETE /representante/disciplinas/3/alunos/41': () =>
        new Response(null, { status: 204 }),
    })
    const alunos = await secao('Alunos da turma (1)')
    expect(alunos.getByText(/matrícula 260000001/)).toBeInTheDocument()
    const botao = alunos.getByRole('button', {
      name: 'Tirar Ana Aluna da turma',
    })

    fireEvent.click(botao)
    expect(chamadas.some((c) => c.metodo === 'DELETE')).toBe(false)

    fireEvent.click(botao)
    expect(
      await screen.findByText('Ana Aluna saiu da turma.'),
    ).toBeInTheDocument()
    expect(
      await screen.findByText(/Nenhum aluno na turma ainda/),
    ).toBeInTheDocument()
  })

  it('mostra o erro ao tirar aluno', async () => {
    vi.spyOn(window, 'confirm').mockReturnValue(true)
    abrir({
      'DELETE /representante/disciplinas/3/alunos/41': () =>
        json({ mensagem: 'Esse aluno não está na turma.' }, 404),
    })

    fireEvent.click(
      (await secao('Alunos da turma (1)')).getByRole('button', {
        name: 'Tirar Ana Aluna da turma',
      }),
    )

    expect(await screen.findByRole('alert')).toHaveTextContent(
      'Esse aluno não está na turma.',
    )
  })
})
