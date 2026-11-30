package com.cancha.common.exception;

import org.springframework.security.access.AccessDeniedException;

/**
 * Recusa por regra do domínio (HTTP 403) cuja mensagem pode ser mostrada ao usuário,
 * como "Você só pode alterar o que você mesmo publicou.". As demais recusas de acesso
 * continuam respondendo só "Acesso negado.".
 */
public class AcessoNegadoException extends AccessDeniedException {

  public AcessoNegadoException(String mensagem) {
    super(mensagem);
  }
}
