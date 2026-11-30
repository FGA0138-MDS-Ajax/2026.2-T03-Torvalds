import { useState } from 'react'

/**
 * Formulário de atividade ou de material. Cada campo vem da lista "campos";
 * valida os obrigatórios e o endereço antes de enviar, e mostra o erro da API.
 */
export default function FormularioPublicacao({
  id,
  titulo,
  campos,
  inicial = {},
  rotuloEnviar,
  aoEnviar,
  aoCancelar,
}) {
  const [valores, setValores] = useState(() =>
    Object.fromEntries(campos.map((c) => [c.nome, inicial[c.nome] ?? ''])),
  )
  const [erro, setErro] = useState('')
  const [enviando, setEnviando] = useState(false)

  function validar() {
    for (const campo of campos) {
      const valor = String(valores[campo.nome] ?? '').trim()
      if (campo.obrigatorio && !valor) return `Preencha: ${campo.rotulo}.`
      if (campo.tipo === 'url' && valor && !/^https?:\/\/\S+$/.test(valor)) {
        return 'O link precisa começar com http:// ou https://.'
      }
    }
    return ''
  }

  async function enviar(evento) {
    evento.preventDefault()
    const problema = validar()
    if (problema) {
      setErro(problema)
      return
    }
    setErro('')
    setEnviando(true)
    try {
      await aoEnviar(valores)
    } catch (falha) {
      setErro(falha.message || 'Não foi possível salvar.')
      setEnviando(false)
    }
  }

  return (
    <form
      className="publicacao-form"
      onSubmit={enviar}
      aria-labelledby={`${id}-cabecalho`}
      noValidate
    >
      <h3 id={`${id}-cabecalho`}>{titulo}</h3>
      {campos.map((campo) => {
        const idCampo = `${id}-${campo.nome}`
        const comum = {
          id: idCampo,
          name: campo.nome,
          value: valores[campo.nome],
          required: campo.obrigatorio,
          onChange: (e) =>
            setValores({ ...valores, [campo.nome]: e.target.value }),
        }
        return (
          <div key={campo.nome} className="publicacao-campo">
            <label htmlFor={idCampo}>
              {campo.rotulo}
              {!campo.obrigatorio && ' (opcional)'}
            </label>
            {campo.tipo === 'textarea' ? (
              <textarea {...comum} rows={3} maxLength={2000} />
            ) : campo.tipo === 'select' ? (
              <select {...comum}>
                <option value="">Escolha…</option>
                {campo.opcoes.map((opcao) => (
                  <option key={opcao}>{opcao}</option>
                ))}
              </select>
            ) : (
              <input
                {...comum}
                type={campo.tipo ?? 'text'}
                maxLength={campo.tipo === 'url' ? 2048 : 120}
              />
            )}
          </div>
        )
      })}
      {erro && (
        <p className="publicacao-erro" role="alert">
          {erro}
        </p>
      )}
      <div className="publicacao-botoes">
        <button type="submit" disabled={enviando}>
          {enviando ? 'Salvando…' : rotuloEnviar}
        </button>
        {aoCancelar && (
          <button type="button" onClick={aoCancelar}>
            Cancelar
          </button>
        )}
      </div>
    </form>
  )
}
