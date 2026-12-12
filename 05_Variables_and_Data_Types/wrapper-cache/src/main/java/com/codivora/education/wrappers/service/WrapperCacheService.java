package com.codivora.education.wrappers.service;

import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class WrapperCacheService {
  public Map<String, Object> demonstrate() {
    Integer smallLeft = 127;
    Integer smallRight = 127;
    Integer largeLeft = 200;
    Integer largeRight = 200;
    Long longLeft = 127L;
    Long longRight = 127L;
    Character charLeft = 'A';
    Character charRight = 'A';
    Boolean boolLeft = true;
    Boolean boolRight = true;
    Double doubleLeft = 1.0;
    Double doubleRight = 1.0;
    return Map.of(
        "integerInsideCache",
        comparison(smallLeft, smallRight),
        "integerOutsideCache",
        comparison(largeLeft, largeRight),
        "longInsideCache",
        comparison(longLeft, longRight),
        "characterInsideCache",
        comparison(charLeft, charRight),
        "booleanCached",
        comparison(boolLeft, boolRight),
        "doubleNotCached",
        comparison(doubleLeft, doubleRight),
        "nullUnboxing",
        nullUnboxing(),
        "cacheRanges",
        Map.of(
            "integer", "-128..127, upper bound tunable via -XX:AutoBoxCacheMax",
            "byteShortLong", "-128..127 fixed",
            "character", "0..127",
            "boolean", "TRUE and FALSE",
            "floatDouble", "never cached"),
        "rule",
        "use equals for wrapper values; identity is an implementation detail");
  }

  private Map<String, Boolean> comparison(Object left, Object right) {
    return Map.of("identityEqual", left == right, "valueEqual", left.equals(right));
  }

  private Map<String, String> nullUnboxing() {
    Integer boxed = null;
    String result;
    try {
      int unboxed = boxed;
      result = "unexpected success: " + unboxed;
    } catch (NullPointerException failure) {
      result = failure.getClass().getSimpleName();
    }
    return Map.of("operation", "int value = (Integer) null", "result", result);
  }
}
