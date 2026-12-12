package com.codivora.education.overrides.domain;

public class Animal {
  public Animal reproduce() {
    return new Animal();
  }

  public String kind() {
    return "Animal";
  }

  public static String category() {
    return "animal-static";
  }
}
