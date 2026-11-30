const doisDigitos = (numero) => String(numero).padStart(2, '0')

/**
 * Data e hora de uma anotação, como "21/10/2026 - 14:00". Montado à mão (e não
 * com toLocaleString) para sair igual em qualquer navegador.
 */
export function formatarDataHora(valor) {
  const data = new Date(valor)

  if (!valor || Number.isNaN(data.getTime())) return ''

  const dia = `${doisDigitos(data.getDate())}/${doisDigitos(data.getMonth() + 1)}/${data.getFullYear()}`

  return `${dia} - ${doisDigitos(data.getHours())}:${doisDigitos(data.getMinutes())}`
}
