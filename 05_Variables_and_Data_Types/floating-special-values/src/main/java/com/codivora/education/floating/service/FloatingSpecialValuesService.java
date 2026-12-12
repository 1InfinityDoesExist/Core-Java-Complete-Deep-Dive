package com.codivora.education.floating.service;

import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class FloatingSpecialValuesService {
  public Map<String, Object> demonstrate() {
    double nan = Double.NaN;
    double positiveZero = 0.0;
    double negativeZero = -0.0;
    return Map.of(
        "nanScenario",
        Map.of(
            "primitiveEquality", nan == nan,
            "wrapperEquality", Double.valueOf(nan).equals(Double.NaN),
            "recommendedCheck", Double.isNaN(nan)),
        "signedZeroScenario",
        Map.of(
            "primitiveEquality", positiveZero == negativeZero,
            "wrapperEquality", Double.valueOf(positiveZero).equals(negativeZero),
            "compareResult", Double.compare(positiveZero, negativeZero)),
        "divisionByZeroScenario",
        Map.of(
            "doubleDivision", String.valueOf(1.0 / 0.0),
            "doubleZeroOverZero", String.valueOf(0.0 / 0.0),
            "integerDivision", integerDivisionByZero()),
        "infinityScenario",
        Map.of(
            "positiveInfinity", String.valueOf(Double.POSITIVE_INFINITY),
            "isInfinite", Double.isInfinite(1.0 / 0.0),
            "infinityMinusInfinity",
                String.valueOf(Double.POSITIVE_INFINITY - Double.POSITIVE_INFINITY)));
  }

  private String integerDivisionByZero() {
    try {
      int result = 1 / 0;
      return "unexpected success: " + result;
    } catch (ArithmeticException failure) {
      return failure.getClass().getSimpleName() + ": " + failure.getMessage();
    }
  }
}
