// @vitest-environment jsdom
import { afterEach, describe, expect, it } from 'vitest'
import { cleanup, render, screen } from '@testing-library/react'
import '@testing-library/jest-dom/vitest'
import { SessaoContext } from '../auth/SessaoContext'
import RepresentantePage from './RepresentantePage'

afterEach(cleanup)

describe('RepresentantePage', () => {
  it('cumprimenta o representante e avisa que a publicação está em construção', () => {
    render(
      <SessaoContext.Provider
        value={{
          perfil: { id: 5, nome: 'Rep Unb', papel: 'REPRESENTANTE_ESCOLAR' },
          entrar: () => {},
          sair: () => {},
        }}
      >
        <RepresentantePage />
      </SessaoContext.Provider>,
    )

    expect(
      screen.getByRole('heading', { name: 'Olá, Rep Unb' }),
    ).toBeInTheDocument()
    expect(screen.getByRole('status')).toHaveTextContent(/em construção/)
  })
})
