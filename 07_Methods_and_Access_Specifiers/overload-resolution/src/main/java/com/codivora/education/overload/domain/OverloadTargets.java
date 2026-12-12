package com.codivora.education.overload.domain;

public final class OverloadTargets {
  private OverloadTargets() {}

  public static final class AllCandidates {
    public String pick(int value) {
      return "int (exact)";
    }

    public String pick(long value) {
      return "long (widening)";
    }

    public String pick(Integer value) {
      return "Integer (boxing)";
    }

    public String pick(int... values) {
      return "int... (varargs)";
    }
  }

  public static final class WideningVersusBoxing {
    public String pick(long value) {
      return "long (widening)";
    }

    public String pick(Integer value) {
      return "Integer (boxing)";
    }

    public String pick(int... values) {
      return "int... (varargs)";
    }
  }

  public static final class BoxingVersusVarargs {
    public String pick(Integer value) {
      return "Integer (boxing)";
    }

    public String pick(int... values) {
      return "int... (varargs)";
    }
  }

  public static final class FixedArityVersusVarargs {
    public String pick(int first, int second) {
      return "fixed (int, int)";
    }

    public String pick(int... values) {
      return "int... (varargs)";
    }
  }
}
