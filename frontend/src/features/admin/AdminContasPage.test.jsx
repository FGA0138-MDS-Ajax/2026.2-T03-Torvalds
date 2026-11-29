// @vitest-environment jsdom
import { afterEach, describe, expect, it, vi } from 'vitest'
import {
  cleanup,
  fireEvent,
  render,
  screen,
  waitFor,
  within,
} from '@testing-library/react'
import '@testing-library/jest-dom/vitest'
import { SessaoContext } from '../auth/SessaoContext'
import AdminContasPage from './AdminContasPage'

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

const CONTAS = [
  {
    id: 1,
    nome: 'Admin',
    email: 'admin@cancha.test',
    matriculaUnB: null,
    papel: 'ADMINISTRADOR_SISTEMA',
    ativo: true,
  },
  {
    id: 2,
    nome: 'Ana Aluna',
    email: 'ana@cancha.test',
    matriculaUnB: '260000001',
    papel: 'ALUNO',
    ativo: true,
  },
  {
    id: 3,
    nome: 'Rui Rep',
    email: 'rui@cancha.test',
    matriculaUnB: null,
    papel: 'REPRESENTANTE_ESCOLAR',
    ativo: false,
  },
]

function abrir(rotas = {}) {
  const chamadas = api({ 'GET /admin/usuarios': () => json(CONTAS), ...rotas })
  render(
    <SessaoContext.Provider
      value={{
        perfil: { id: 1, nome: 'Admin', papel: 'ADMINISTRADOR_SISTEMA' },
        entrar: () => {},
        sair: () => {},
      }}
    >
      <AdminContasPage />
    </SessaoContext.Provider>,
  )
  return chamadas
}

const item = async (nome) =>
  within(
    (
      await screen.findByText(nome, { exact: false, selector: 'strong' })
    ).closest('li'),
  )

describe('AdminContasPage', () => {
  it('lista as contas com perfil e situação', async () => {
    abrir()

    const ana = await item('Ana Aluna')
    expect(ana.getByText('ana@cancha.test')).toBeInTheDocument()
    expect(ana.getByText('Matrícula 260000001')).toBeInTheDocument()
    expect(ana.getByLabelText('Perfil')).toHaveValue('ALUNO')
    expect(ana.getByText('Ativa')).toBeInTheDocument()
    expect((await item('Rui Rep')).getByText('Desativada')).toBeInTheDocument()
  })

  it('não deixa mexer na própria conta', async () => {
    abrir()

    const propria = await item('Admin (você)')
    expect(propria.getByLabelText('Perfil')).toBeDisabled()
    expect(propria.getByRole('button', { name: /Desativar/ })).toBeDisabled()
    expect(propria.getByRole('button', { name: /Excluir/ })).toBeDisabled()
  })

  it('concede o perfil de Administrador depois de confirmar a perda dos dados de aluno', async () => {
    const confirmar = vi.spyOn(window, 'confirm').mockReturnValue(true)
    const chamadas = abrir({
      'PATCH /admin/usuarios/2/papel': (corpo) =>
        json({ ...CONTAS[1], matriculaUnB: null, papel: corpo.papel }),
    })

    fireEvent.change((await item('Ana Aluna')).getByLabelText('Perfil'), {
      target: { value: 'ADMINISTRADOR_SISTEMA' },
    })

    expect(await screen.findByRole('status')).toHaveTextContent(
      'Ana Aluna agora é Administrador.',
    )
    expect(confirmar).toHaveBeenCalledWith(
      expect.stringMatching(/deixará de ser Aluno/),
    )
    expect(chamadas.at(-1)).toEqual({
      metodo: 'PATCH',
      caminho: '/admin/usuarios/2/papel',
      corpo: { papel: 'ADMINISTRADOR_SISTEMA' },
    })
    expect((await item('Ana Aluna')).getByLabelText('Perfil')).toHaveValue(
      'ADMINISTRADOR_SISTEMA',
    )
  })

  it('não troca o perfil do aluno se a confirmação for cancelada', async () => {
    vi.spyOn(window, 'confirm').mockReturnValue(false)
    const chamadas = abrir()

    fireEvent.change((await item('Ana Aluna')).getByLabelText('Perfil'), {
      target: { value: 'REPRESENTANTE_ESCOLAR' },
    })

    expect(chamadas.map((c) => c.metodo)).toEqual(['GET'])
  })

  it('troca o perfil do representante sem pedir confirmação', async () => {
    const confirmar = vi.spyOn(window, 'confirm')
    abrir({
      'PATCH /admin/usuarios/3/papel': (corpo) =>
        json({ ...CONTAS[2], papel: corpo.papel }),
    })

    fireEvent.change((await item('Rui Rep')).getByLabelText('Perfil'), {
      target: { value: 'ALUNO' },
    })

    expect(await screen.findByRole('status')).toHaveTextContent(
      'Rui Rep agora é Aluno.',
    )
    expect(confirmar).not.toHaveBeenCalled()
  })

  it('desativa e reativa contas', async () => {
    const chamadas = abrir({
      'PATCH /admin/usuarios/2/ativo': (corpo) =>
        json({ ...CONTAS[1], ativo: corpo.ativo }),
      'PATCH /admin/usuarios/3/ativo': (corpo) =>
        json({ ...CONTAS[2], ativo: corpo.ativo }),
    })

    fireEvent.click(
      (await item('Ana Aluna')).getByRole('button', {
        name: 'Desativar a conta de Ana Aluna',
      }),
    )
    expect(await screen.findByRole('status')).toHaveTextContent(
      'Conta de Ana Aluna desativada.',
    )
    expect(
      (await item('Ana Aluna')).getByText('Desativada'),
    ).toBeInTheDocument()

    fireEvent.click(
      (await item('Rui Rep')).getByRole('button', {
        name: 'Reativar a conta de Rui Rep',
      }),
    )
    await waitFor(() =>
      expect(screen.getByRole('status')).toHaveTextContent(
        'Conta de Rui Rep reativada.',
      ),
    )
    expect(
      chamadas.filter((c) => c.metodo === 'PATCH').map((c) => c.corpo),
    ).toEqual([{ ativo: false }, { ativo: true }])
  })

  it('exclui só depois da confirmação', async () => {
    const confirmar = vi
      .spyOn(window, 'confirm')
      .mockReturnValueOnce(false)
      .mockReturnValueOnce(true)
    const chamadas = abrir({
      'DELETE /admin/usuarios/3': () => new Response(null, { status: 204 }),
    })
    const botao = (await item('Rui Rep')).getByRole('button', {
      name: 'Excluir a conta de Rui Rep',
    })

    fireEvent.click(botao)
    expect(chamadas.some((c) => c.metodo === 'DELETE')).toBe(false)

    fireEvent.click(botao)
    expect(await screen.findByRole('status')).toHaveTextContent(
      'Conta de Rui Rep excluída.',
    )
    expect(screen.queryByText('Rui Rep')).toBeNull()
    expect(confirmar).toHaveBeenLastCalledWith(
      expect.stringMatching(/não pode ser desfeita/),
    )
  })

  it('mostra o erro da API', async () => {
    abrir({
      'PATCH /admin/usuarios/2/ativo': () =>
        json({ mensagem: 'Você não pode desativar a própria conta.' }, 409),
    })

    fireEvent.click(
      (await item('Ana Aluna')).getByRole('button', { name: /Desativar/ }),
    )

    expect(await screen.findByRole('alert')).toHaveTextContent(
      'Você não pode desativar a própria conta.',
    )
  })

  it('avisa quando as contas não carregam', async () => {
    api({
      'GET /admin/usuarios': () => json({ mensagem: 'Acesso negado.' }, 403),
    })
    render(
      <SessaoContext.Provider
        value={{ perfil: { id: 1 }, entrar: () => {}, sair: () => {} }}
      >
        <AdminContasPage />
      </SessaoContext.Provider>,
    )

    expect(await screen.findByRole('alert')).toHaveTextContent('Acesso negado.')
  })
})
