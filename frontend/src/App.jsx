import { Navigate, Route, Routes } from 'react-router'
import AdminContasPage from './features/admin/AdminContasPage'
import AdminDisciplinasPage from './features/admin/AdminDisciplinasPage'
import AgendaPage from './features/agenda/AgendaPage'
import CadastroPage from './features/auth/CadastroPage'
import AnotacoesPage from './features/anotacoes/AnotacoesPage'
import LoginPage from './features/auth/LoginPage'
import RotaDoPerfil from './features/auth/RotaDoPerfil'
import RotaProtegida from './features/auth/RotaProtegida'
import { useSessao } from './features/auth/useSessao'
import ConfiguracoesPage from './features/configuracoes/ConfiguracoesPage'
import PaginaDisciplina from './features/disciplinas/PaginaDisciplina'
import InicioPage from './features/inicio/InicioPage'
import MateriasPage from './features/materias/MateriasPage'
import PerfilPage from './features/perfil/PerfilPage'
import PublicacaoDisciplinaPage from './features/representante/PublicacaoDisciplinaPage'
import RepresentantePage from './features/representante/RepresentantePage'
import { ADMINISTRADOR, ALUNO, REPRESENTANTE } from './shared/auth/perfis'
import PaginaNaoEncontrada from './shared/components/PaginaNaoEncontrada'
import LayoutBase from './shared/layout/LayoutBase'
import TituloDaPagina from './shared/layout/TituloDaPagina'

function RotaLogin() {
  const { perfil, entrar } = useSessao()

  if (perfil) {
    return <Navigate to="/" replace />
  }

  return <LoginPage onEntrar={entrar} />
}

function RotaCadastro() {
  const { perfil } = useSessao()

  if (perfil) {
    return <Navigate to="/" replace />
  }

  return <CadastroPage />
}

function App() {
  return (
    <>
      <TituloDaPagina />
      <Routes>
        <Route path="/login" element={<RotaLogin />} />
        <Route path="/cadastro" element={<RotaCadastro />} />
        <Route element={<RotaProtegida />}>
          <Route element={<LayoutBase />}>
            {/* Cada perfil só abre as próprias telas; o resto leva à inicial dele */}
            <Route element={<RotaDoPerfil papeis={[ALUNO]} />}>
              <Route index element={<InicioPage />} />
              <Route path="materias" element={<MateriasPage />} />
              <Route path="disciplinas/:id" element={<PaginaDisciplina />} />
              <Route path="agenda" element={<AgendaPage />} />
              <Route path="anotacoes" element={<AnotacoesPage />} />
            </Route>
            <Route element={<RotaDoPerfil papeis={[REPRESENTANTE]} />}>
              <Route path="representante" element={<RepresentantePage />} />
              <Route
                path="representante/disciplinas/:id"
                element={<PublicacaoDisciplinaPage />}
              />
            </Route>
            <Route element={<RotaDoPerfil papeis={[ADMINISTRADOR]} />}>
              <Route path="admin" element={<AdminContasPage />} />
              <Route
                path="admin/disciplinas"
                element={<AdminDisciplinasPage />}
              />
            </Route>
            <Route path="configuracoes" element={<ConfiguracoesPage />} />
            <Route path="perfil" element={<PerfilPage />} />
          </Route>
        </Route>
        <Route path="*" element={<PaginaNaoEncontrada />} />
      </Routes>
    </>
  )
}

export default App
