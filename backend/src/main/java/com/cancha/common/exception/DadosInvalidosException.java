package com.cancha.common.exception;

/** Pedido com um valor que a regra de negócio não aceita; vira HTTP 400. */
public class DadosInvalidosException extends RuntimeException {
  public DadosInvalidosException(String mensagem) {
    super(mensagem);
  }
}
