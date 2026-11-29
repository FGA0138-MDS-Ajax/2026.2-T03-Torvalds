package com.cancha.admin.exception;

/** Pedido válido, mas que a regra de negócio não permite; vira HTTP 409. */
public class OperacaoNaoPermitidaException extends RuntimeException {
  public OperacaoNaoPermitidaException(String mensagem) {
    super(mensagem);
  }
}
