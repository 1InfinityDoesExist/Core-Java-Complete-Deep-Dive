package com.codivora.education.bounded.domain;

import java.util.ArrayList;
import java.util.List;

public abstract class FluentBuilder<T extends FluentBuilder<T>> {
  private final List<String> steps = new ArrayList<>();

  protected abstract T self();

  public T step(String name) {
    steps.add(name);
    return self();
  }

  public List<String> steps() {
    return List.copyOf(steps);
  }
}
