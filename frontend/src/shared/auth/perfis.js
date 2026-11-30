// Os três perfis da API (campo "papel" do GET /me) e a tela inicial de cada um.
export const ALUNO = 'ALUNO'
export const REPRESENTANTE = 'REPRESENTANTE_ESCOLAR'
export const ADMINISTRADOR = 'ADMINISTRADOR_SISTEMA'

export const NOME_DO_PERFIL = {
  [ALUNO]: 'Aluno',
  [REPRESENTANTE]: 'Representante escolar',
  [ADMINISTRADOR]: 'Administrador',
}

const INICIO_DO_PERFIL = {
  [ALUNO]: '/',
  [REPRESENTANTE]: '/representante',
  [ADMINISTRADOR]: '/admin',
}

// Sem "papel" (API antiga), a conta é tratada como de aluno, como era antes.
export function papelDe(perfil) {
  return perfil?.papel ?? ALUNO
}

export function inicioDoPerfil(perfil) {
  return INICIO_DO_PERFIL[papelDe(perfil)] ?? '/'
}
