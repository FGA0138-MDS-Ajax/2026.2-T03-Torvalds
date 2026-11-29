// Botão de olho dos campos de senha (#200). O rótulo não muda: o estado vai em
// aria-pressed, que o leitor de tela anuncia como "pressionado" ou não.
export default function BotaoMostrarSenha({
  campo,
  rotulo,
  mostrando,
  onAlternar,
}) {
  return (
    <button
      className="login-password-toggle"
      type="button"
      aria-label={rotulo}
      aria-controls={campo}
      aria-pressed={mostrando}
      title={mostrando ? 'Ocultar' : 'Mostrar'}
      onClick={onAlternar}
    >
      <svg
        viewBox="0 0 24 24"
        fill="none"
        stroke="currentColor"
        strokeWidth="1.5"
        aria-hidden="true"
      >
        <path d="M2 12s3.5-6 10-6 10 6 10 6-3.5 6-10 6S2 12 2 12Z" />
        <circle cx="12" cy="12" r="3" />
        {!mostrando && <path d="m3 21 18-18" />}
      </svg>
    </button>
  )
}
