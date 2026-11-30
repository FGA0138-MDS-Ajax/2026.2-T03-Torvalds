// @vitest-environment jsdom
import { afterEach, describe, expect, it } from 'vitest'
import { cleanup, render, screen } from '@testing-library/react'
import '@testing-library/jest-dom/vitest'
import { MemoryRouter, Route, Routes } from 'react-router'
import { SessaoContext } from './SessaoContext'
import RotaDoPerfil from './RotaDoPerfil'

afterEach(cleanup)

function abrir(caminho, perfil) {
  render(
    <SessaoContext.Provider
      value={{ perfil, entrar: () => {}, sair: () => {} }}
    >
      <MemoryRouter initialEntries={[caminho]}>
        <Routes>
          <Route element={<RotaDoPerfil papeis={['ALUNO']} />}>
            <Route path="/" element={<p>Tela do aluno</p>} />
          </Route>
          <Route element={<RotaDoPerfil papeis={['REPRESENTANTE_ESCOLAR']} />}>
            <Route
              path="/representante"
              element={<p>Tela do representante</p>}
            />
          </Route>
          <Route element={<RotaDoPerfil papeis={['ADMINISTRADOR_SISTEMA']} />}>
            <Route path="/admin" element={<p>Tela do administrador</p>} />
          </Route>
        </Routes>
      </MemoryRouter>
    </SessaoContext.Provider>,
  )
}

describe('RotaDoPerfil', () => {
  it.each([
    ['ALUNO', '/admin', 'Tela do aluno'],
    ['ALUNO', '/representante', 'Tela do aluno'],
    ['REPRESENTANTE_ESCOLAR', '/', 'Tela do representante'],
    ['REPRESENTANTE_ESCOLAR', '/admin', 'Tela do representante'],
    ['ADMINISTRADOR_SISTEMA', '/', 'Tela do administrador'],
    ['ADMINISTRADOR_SISTEMA', '/representante', 'Tela do administrador'],
  ])('leva o perfil %s de %s para a própria tela', (papel, caminho, tela) => {
    abrir(caminho, { id: 1, nome: 'Conta', papel })

    expect(screen.getByText(tela)).toBeInTheDocument()
  })

  it('trata a conta sem papel como aluno', () => {
    abrir('/admin', { id: 1, nome: 'Conta' })

    expect(screen.getByText('Tela do aluno')).toBeInTheDocument()
  })
})
