package com.codivora.education.stringpool.service;

import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class StringPoolService {
  public Map<String, Object> demonstrate() {
    String firstLiteral = "hi";
    String secondLiteral = "hi";
    String constructed = new String("hi");
    String original = "cat";
    String ignoredResult = original.concat("s");

    String compiledConstant = "ab";
    String foldedFromLiterals = "a" + "b";
    String runtimePart = "a";
    String runtimeConcat = runtimePart + "b";

    return Map.of(
        "literalScenario",
        Map.of(
            "identityEqual",
            firstLiteral == secondLiteral,
            "valueEqual",
            firstLiteral.equals(secondLiteral)),
        "constructedScenario",
        Map.of(
            "identityEqual",
            firstLiteral == constructed,
            "valueEqual",
            firstLiteral.equals(constructed)),
        "internScenario",
        Map.of("identityEqual", firstLiteral == constructed.intern()),
        "constantFoldingScenario",
        Map.of(
            "literalEqualsCompileTimeFold", compiledConstant == foldedFromLiterals,
            "literalEqualsRuntimeConcat", compiledConstant == runtimeConcat,
            "literalEqualsInternedRuntime", compiledConstant == runtimeConcat.intern()),
        "immutabilityScenario",
        Map.of("original", original, "returned", ignoredResult, "originalChanged", false));
  }
}
