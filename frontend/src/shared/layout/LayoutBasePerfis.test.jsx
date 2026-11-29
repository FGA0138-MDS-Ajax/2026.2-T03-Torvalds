// @vitest-environment jsdom
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest'
import { cleanup, render, screen, within } from '@testing-library/react'
import '@testing-library/jest-dom/vitest'
import { MemoryRouter, Route, Routes } from 'react-router'
import { SessaoContext } from '../../features/auth/SessaoContext'
import LayoutBase from './LayoutBase'

beforeEach(() => {
  vi.stubGlobal(
    'fetch',
    vi.fn(async () => new Response('[]', { status: 200 })),
  )
})

afterEach(() => {
  cleanup()
  vi.unstubAllGlobals()
})

function abrir(papel) {
  render(
    <SessaoContext.Provider
      value={{
        perfil: { id: 1, nome: 'Conta Teste', papel },
        entrar: () => {},
        sair: () => {},
      }}
    >
      <MemoryRouter initialEntries={['/x']}>
        <Routes>
          <Route element={<LayoutBase />}>
            <Route path="/x" element={<p>conteúdo</p>} />
          </Route>
        </Routes>
      </MemoryRouter>
    </SessaoContext.Provider>,
  )
  return within(screen.getByRole('navigation', { name: 'Menu principal' }))
}

const nomesDoMenu = (menu) =>
  menu.getAllByRole('link').map((link) => link.textContent)

describe('menu por perfil', () => {
  it('o aluno vê as telas dele e os avisos de prazo', () => {
    const menu = abrir('ALUNO')

    expect(nomesDoMenu(menu)).toEqual(
      expect.arrayContaining(['Início', 'Matérias', 'Anotações', 'Agenda']),
    )
    expect(menu.queryByRole('link', { name: 'Contas' })).toBeNull()
    expect(
      screen.getByRole('button', { name: /Notificações/ }),
    ).toBeInTheDocument()
  })

  it('o administrador vê só o menu de administração, sem avisos de prazo', () => {
    const menu = abrir('ADMINISTRADOR_SISTEMA')

    expect(menu.getByRole('link', { name: 'Contas' })).toHaveAttribute(
      'href',
      '/admin',
    )
    expect(menu.getByRole('link', { name: 'Disciplinas' })).toHaveAttribute(
      'href',
      '/admin/disciplinas',
    )
    expect(menu.queryByRole('link', { name: 'Matérias' })).toBeNull()
    expect(screen.queryByRole('button', { name: /Notificações/ })).toBeNull()
    expect(fetch).not.toHaveBeenCalled()
  })

  it('o representante não vê as telas do aluno nem as de administração', () => {
    const menu = abrir('REPRESENTANTE_ESCOLAR')

    expect(menu.getByRole('link', { name: 'Disciplinas' })).toHaveAttribute(
      'href',
      '/representante',
    )
    expect(menu.queryByRole('link', { name: 'Matérias' })).toBeNull()
    expect(menu.queryByRole('link', { name: 'Contas' })).toBeNull()
  })
})
