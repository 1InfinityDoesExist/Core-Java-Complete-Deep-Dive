package com.codivora.education.abstraction.domain;

public abstract class AbstractChannel {
  private final String name;
  private final int maxAttempts;
  private int attemptsUsed;

  protected AbstractChannel(String name, int maxAttempts) {
    this.name = name;
    this.maxAttempts = maxAttempts;
  }

  public final DeliveryOutcome send(String message) {
    for (int attempt = 1; attempt <= maxAttempts; attempt++) {
      attemptsUsed = attempt;
      if (deliver(prefix() + message)) {
        return new DeliveryOutcome(name, attempt, true);
      }
    }
    return new DeliveryOutcome(name, attemptsUsed, false);
  }

  protected String prefix() {
    return "[" + name + "] ";
  }

  protected abstract boolean deliver(String payload);
}
