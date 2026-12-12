package com.codivora.education.overload.domain;

public final class OverloadResolver {
  public String prefer(long value) {
    return "widening(long)";
  }

  public String prefer(Integer value) {
    return "boxing(Integer)";
  }

  public String prefer(int... values) {
    return "varargs(int...)";
  }

  public String withoutWidening(Integer value) {
    return "boxing(Integer)";
  }

  public String withoutWidening(int... values) {
    return "varargs(int...)";
  }
}
