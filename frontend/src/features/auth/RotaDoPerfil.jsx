import { Navigate, Outlet } from 'react-router'
import { inicioDoPerfil, papelDe } from '../../shared/auth/perfis'
import { useSessao } from './useSessao'

/**
 * Deixa passar só os perfis informados. Os outros vão para a tela inicial do
 * próprio perfil, para que cada um veja apenas as telas que pode usar.
 */
export default function RotaDoPerfil({ papeis }) {
  const { perfil } = useSessao()

  if (!papeis.includes(papelDe(perfil))) {
    return <Navigate to={inicioDoPerfil(perfil)} replace />
  }

  return <Outlet />
}
