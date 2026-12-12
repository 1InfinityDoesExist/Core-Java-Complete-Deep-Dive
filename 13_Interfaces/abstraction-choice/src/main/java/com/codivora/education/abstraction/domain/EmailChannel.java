package com.codivora.education.abstraction.domain;

public final class EmailChannel extends AbstractChannel implements Retryable, Traceable {
  private int calls;

  public EmailChannel() {
    super("email", 3);
  }

  @Override
  protected boolean deliver(String payload) {
    calls++;
    return calls >= 2;
  }
}
