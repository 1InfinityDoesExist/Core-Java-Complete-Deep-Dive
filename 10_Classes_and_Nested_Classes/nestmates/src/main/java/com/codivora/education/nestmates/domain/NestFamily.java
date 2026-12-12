package com.codivora.education.nestmates.domain;

public class NestFamily {
  private final String secret;

  public NestFamily(String secret) {
    this.secret = secret;
  }

  public Inner newInner() {
    return new Inner();
  }

  public class Inner {
    public static final String LABEL = "inner-static-allowed-since-java-16";
    private static int constructedInnerInstances;

    public Inner() {
      constructedInnerInstances++;
    }

    public String readOuterSecret() {
      return secret;
    }

    public int constructedInnerInstances() {
      return constructedInnerInstances;
    }
  }

  public static class StaticNested {
    public String describe() {
      return "self-contained nestmate that keeps no reference to a NestFamily instance";
    }
  }
}
