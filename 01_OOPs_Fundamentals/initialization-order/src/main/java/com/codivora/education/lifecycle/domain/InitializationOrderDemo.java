package com.codivora.education.lifecycle.domain;

import java.util.ArrayList;
import java.util.List;

public final class InitializationOrderDemo {
  private static final List<String> STEPS = new ArrayList<>();
  private static final String STATIC_FIELD = record("static field");

  static {
    record("static block");
  }

  private final String instanceField = record("instance field");

  {
    record("instance block");
  }

  public InitializationOrderDemo() {
    record("constructor body");
  }

  private static String record(String step) {
    STEPS.add(step);
    return step;
  }

  public static List<String> steps() {
    return List.copyOf(STEPS);
  }
}
