package com.codivora.education.ctorvirtual.domain;

public class Base {
  private final String nameSeenDuringConstruction;

  protected Base() {
    this.nameSeenDuringConstruction = describe();
  }

  protected String describe() {
    return "base";
  }

  public String nameSeenDuringConstruction() {
    return nameSeenDuringConstruction;
  }
}
