package com.codivora.education.ctorvirtual.domain;

public class Sub extends Base {
  private final String name = seedName();

  @Override
  protected String describe() {
    return name;
  }

  public String currentName() {
    return name;
  }

  private static String seedName() {
    return "Rex";
  }
}
