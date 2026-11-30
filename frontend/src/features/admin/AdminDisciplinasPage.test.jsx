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
import AdminDisciplinasPage from './AdminDisciplinasPage'

afterEach(() => {
  cleanup()
  vi.unstubAllGlobals()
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

const DISCIPLINAS = [
  {
    id: 2,
    nome: 'Teoria dos Números',
    periodoLetivo: '2026.2',
    representantes: [],
  },
  {
    id: 1,
    nome: 'Compiladores',
    periodoLetivo: '2026.2',
    representantes: [{ id: 7, nome: 'Rui Rep', email: 'rui@cancha.test' }],
  },
]

const CONTAS = [
  {
    id: 7,
    nome: 'Rui Rep',
    email: 'rui@cancha.test',
    papel: 'REPRESENTANTE_ESCOLAR',
    ativo: true,
  },
  {
    id: 8,
    nome: 'Bia Rep',
    email: 'bia@cancha.test',
    papel: 'REPRESENTANTE_ESCOLAR',
    ativo: true,
  },
  {
    id: 9,
    nome: 'Ana Aluna',
    email: 'ana@cancha.test',
    papel: 'ALUNO',
    ativo: true,
  },
  {
    id: 10,
    nome: 'Rep Inativo',
    email: 'x@cancha.test',
    papel: 'REPRESENTANTE_ESCOLAR',
    ativo: false,
  },
]

function abrir(rotas = {}) {
  const chamadas = api({
    'GET /admin/disciplinas': () => json(DISCIPLINAS),
    'GET /admin/usuarios': () => json(CONTAS),
    ...rotas,
  })
  render(<AdminDisciplinasPage />)
  return chamadas
}

const lista = async () =>
  within(await screen.findByRole('list', { name: 'Disciplinas oficiais' }))

function preencherNova(nome, periodo) {
  fireEvent.change(screen.getByLabelText('Nome'), { target: { value: nome } })
  fireEvent.change(screen.getByLabelText('Período letivo'), {
    target: { value: periodo },
  })
  fireEvent.click(screen.getByRole('button', { name: 'Criar disciplina' }))
}

describe('AdminDisciplinasPage', () => {
  it('lista as disciplinas por período e nome', async () => {
    abrir()

    const nomes = (await lista())
      .getAllByRole('listitem')
      .map((li) => li.querySelector('strong').textContent)
    expect(nomes).toEqual(['Compiladores', 'Teoria dos Números'])
  })

  it('cria uma disciplina', async () => {
    const chamadas = abrir({
      'POST /admin/disciplinas': (corpo) =>
        json({ id: 9, ...corpo, representantes: [] }, 201),
    })
    await lista()

    preencherNova('  Cálculo 1 ', '2027.1')

    expect(await screen.findByRole('status')).toHaveTextContent(
      'Disciplina Cálculo 1 criada. Escolha os representantes dela.',
    )
    expect(chamadas.at(-1).corpo).toEqual({
      nome: 'Cálculo 1',
      periodoLetivo: '2027.1',
    })
    expect((await lista()).getByText('Cálculo 1')).toBeInTheDocument()
  })

  it('valida nome e período antes de enviar', async () => {
    const chamadas = abrir()
    await lista()

    preencherNova('', '2027.1')
    expect(screen.getByRole('alert')).toHaveTextContent('Informe o nome')

    preencherNova('Cálculo 1', '2027')
    expect(screen.getByRole('alert')).toHaveTextContent('formato 2027.1')
    expect(chamadas.filter((c) => c.metodo !== 'GET')).toHaveLength(0)
  })

  it('mostra o aviso de disciplina repetida', async () => {
    abrir({
      'POST /admin/disciplinas': () =>
        json(
          { mensagem: 'Já existe uma disciplina com esse nome nesse período.' },
          409,
        ),
    })
    await lista()

    preencherNova('Compiladores', '2026.2')

    expect(await screen.findByRole('alert')).toHaveTextContent(
      'Já existe uma disciplina com esse nome nesse período.',
    )
  })

  it('edita o nome e o período', async () => {
    const chamadas = abrir({
      'PUT /admin/disciplinas/1': (corpo) =>
        json({ ...DISCIPLINAS[1], ...corpo }),
    })

    fireEvent.click(
      (await lista()).getByRole('button', { name: 'Editar Compiladores' }),
    )
    fireEvent.change(screen.getByLabelText('Nome', { selector: '#nome-1' }), {
      target: { value: 'Compiladores 2' },
    })
    fireEvent.change(screen.getByLabelText('Período'), {
      target: { value: '2027.1' },
    })
    fireEvent.click(screen.getByRole('button', { name: 'Salvar' }))

    expect(await screen.findByRole('status')).toHaveTextContent(
      'Disciplina Compiladores 2 salva.',
    )
    expect(chamadas.at(-1)).toEqual({
      metodo: 'PUT',
      caminho: '/admin/disciplinas/1',
      corpo: { nome: 'Compiladores 2', periodoLetivo: '2027.1' },
    })
  })

  it('cancela a edição e valida o período ao salvar', async () => {
    const chamadas = abrir()

    fireEvent.click(
      (await lista()).getByRole('button', { name: 'Editar Compiladores' }),
    )
    fireEvent.change(screen.getByLabelText('Período'), {
      target: { value: '26' },
    })
    fireEvent.click(screen.getByRole('button', { name: 'Salvar' }))
    expect(screen.getByRole('alert')).toHaveTextContent('formato 2027.1')

    fireEvent.click(screen.getByRole('button', { name: 'Cancelar' }))
    expect(
      screen.getByRole('button', { name: 'Editar Compiladores' }),
    ).toBeInTheDocument()
    expect(chamadas.filter((c) => c.metodo !== 'GET')).toHaveLength(0)
  })

  it('avisa quando as disciplinas não carregam', async () => {
    api({
      'GET /admin/disciplinas': () => json({ mensagem: 'Acesso negado.' }, 403),
    })
    render(<AdminDisciplinasPage />)

    expect(await screen.findByRole('alert')).toHaveTextContent('Acesso negado.')
  })

  it('mostra os representantes de cada turma', async () => {
    abrir()

    const compiladores = within(
      (await screen.findByText('Compiladores')).closest('li'),
    )
    expect(
      compiladores.getByText(/Representantes: Rui Rep/),
    ).toBeInTheDocument()
    const teoria = within(screen.getByText('Teoria dos Números').closest('li'))
    expect(teoria.getByText(/Representantes: nenhum/)).toBeInTheDocument()
  })

  it('escolhe os representantes só entre contas de Representante ativas', async () => {
    const chamadas = abrir({
      'PUT /admin/disciplinas/2/representantes': (corpo) =>
        json({
          ...DISCIPLINAS[0],
          representantes: CONTAS.filter((c) =>
            corpo.representanteIds.includes(c.id),
          ),
        }),
    })

    fireEvent.click(
      await screen.findByRole('button', {
        name: 'Escolher os representantes de Teoria dos Números',
      }),
    )
    const grupo = within(
      screen.getByRole('group', {
        name: 'Representantes de Teoria dos Números',
      }),
    )
    expect(grupo.getAllByRole('checkbox')).toHaveLength(2)
    expect(grupo.queryByText(/Ana Aluna/)).toBeNull()
    fireEvent.click(grupo.getByLabelText(/Bia Rep/))
    fireEvent.click(
      screen.getByRole('button', { name: 'Salvar representantes' }),
    )

    expect(await screen.findByRole('status')).toHaveTextContent(
      'Representantes de Teoria dos Números salvos.',
    )
    expect(chamadas.at(-1)).toEqual({
      metodo: 'PUT',
      caminho: '/admin/disciplinas/2/representantes',
      corpo: { representanteIds: [8] },
    })
  })
})
