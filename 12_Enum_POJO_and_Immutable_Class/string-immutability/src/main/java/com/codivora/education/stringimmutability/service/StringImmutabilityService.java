package com.codivora.education.stringimmutability.service;

import com.codivora.education.stringimmutability.dto.ImmutabilityView;
import com.codivora.education.stringimmutability.dto.PoolView;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;

@Service
public class StringImmutabilityService {
  public PoolView pool() {
    String literalA = "USA";
    String literalB = "USA";
    String runtimeBuilt = new StringBuilder("US").append("A").toString();
    return new PoolView(
        literalA,
        literalA == literalB,
        runtimeBuilt != literalA,
        runtimeBuilt.intern() == literalA,
        "equal string literals share one pooled instance; a string built at runtime is a "
            + "distinct object until intern() returns the pooled copy");
  }

  public ImmutabilityView immutability() {
    String original = "hello";
    String transformed = original.toUpperCase(Locale.ROOT);
    int firstHash = original.hashCode();
    int secondHash = original.hashCode();
    return new ImmutabilityView(
        original,
        transformed,
        original.equals("hello"),
        transformed != original,
        Modifier.isFinal(String.class.getModifiers()),
        firstHash == secondHash,
        List.of(
            "the string pool can safely share one copy of each literal",
            "hashCode is computed once and cached, making String a fast map key",
            "an unchanging object is thread-safe to share with no locks",
            "a validated value cannot be swapped before use, closing check-then-swap attacks"),
        "every transforming String method returns a new String and leaves the original "
            + "unchanged, because String is final with a private final backing array");
  }
}
