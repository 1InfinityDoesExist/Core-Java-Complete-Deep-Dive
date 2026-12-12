package com.codivora.education.memory.domain;

public class MetaspaceProbe {
  private final long marker = System.nanoTime();

  public long marker() {
    return marker;
  }
}
