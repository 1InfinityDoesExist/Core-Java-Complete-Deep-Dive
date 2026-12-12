package com.codivora.education.overrides.domain;

public class Dog extends Animal {
  @Override
  public Dog reproduce() {
    return new Dog();
  }

  @Override
  public String kind() {
    return "Dog";
  }

  public static String category() {
    return "dog-static";
  }
}
