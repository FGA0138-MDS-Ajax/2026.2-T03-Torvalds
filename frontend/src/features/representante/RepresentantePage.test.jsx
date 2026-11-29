// @vitest-environment jsdom
import { afterEach, describe, expect, it, vi } from 'vitest'
import { cleanup, fireEvent, render, screen } from '@testing-library/react'
import '@testing-library/jest-dom/vitest'
import { MemoryRouter } from 'react-router'
import { SessaoContext } from '../auth/SessaoContext'
import RepresentantePage from './RepresentantePage'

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

function abrir() {
  render(
    <SessaoContext.Provider
      value={{
        perfil: { id: 5, nome: 'Rep Unb', papel: 'REPRESENTANTE_ESCOLAR' },
        entrar: () => {},
        sair: () => {},
      }}
    >
      <MemoryRouter>
        <RepresentantePage />
      </MemoryRouter>
    </SessaoContext.Provider>,
  )
}

describe('RepresentantePage', () => {
  it('lista as disciplinas oficiais com link para publicar', async () => {
    api({
      'GET /representante/disciplinas': () =>
        json([
          {
            id: 3,
            nome: 'Compiladores',
            periodoLetivo: '2026.2',
          },
        ]),
    })
    abrir()

    expect(
      screen.getByRole('heading', { name: 'Olá, Rep Unb' }),
    ).toBeInTheDocument()
    expect(
      await screen.findByRole('link', { name: /Compiladores/ }),
    ).toHaveAttribute('href', '/representante/disciplinas/3')
  })

  it('avisa quando o representante ainda não tem turma', async () => {
    api({ 'GET /representante/disciplinas': () => json([]) })
    abrir()

    expect(
      await screen.findByText(/ainda não cuida de nenhuma turma/),
    ).toBeInTheDocument()
  })

  it('mostra o erro e tenta de novo', async () => {
    let falhar = true
    api({
      'GET /representante/disciplinas': () =>
        falhar
          ? json({ mensagem: 'Acesso negado.' }, 403)
          : json([{ id: 1, nome: 'MDS', periodoLetivo: '2026.2' }]),
    })
    abrir()

    expect(await screen.findByRole('alert')).toHaveTextContent('Acesso negado.')
    falhar = false
    fireEvent.click(screen.getByRole('button', { name: 'Tentar novamente' }))
    expect(await screen.findByRole('link', { name: /MDS/ })).toBeInTheDocument()
  })
})
