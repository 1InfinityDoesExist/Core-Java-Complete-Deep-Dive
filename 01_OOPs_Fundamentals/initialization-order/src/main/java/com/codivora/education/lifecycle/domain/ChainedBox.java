package com.codivora.education.lifecycle.domain;

import java.util.ArrayList;
import java.util.List;

public final class ChainedBox {
  private final int width;
  private final int height;
  private final List<String> trace = new ArrayList<>();

  public ChainedBox() {
    this(1, 1);
    trace.add("no-arg constructor body");
  }

  public ChainedBox(int width, int height) {
    trace.add("two-arg constructor body");
    this.width = width;
    this.height = height;
  }

  public int width() {
    return width;
  }

  public int height() {
    return height;
  }

  public List<String> trace() {
    return List.copyOf(trace);
  }
}
