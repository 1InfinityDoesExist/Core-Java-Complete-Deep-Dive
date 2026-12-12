package com.codivora.education.equality.service;

import com.codivora.education.equality.domain.CityKey;
import com.codivora.education.equality.domain.EqualsOnlyKey;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class EqualsHashCodeService {
  private static final int WIDE_CAPACITY = 1 << 16;

  public Map<String, Object> demonstrate() {
    Map<EqualsOnlyKey, String> brokenMap = new HashMap<>(WIDE_CAPACITY);
    brokenMap.put(new EqualsOnlyKey("Paris", 1), "metro");
    String brokenLookup = brokenMap.get(new EqualsOnlyKey("Paris", 1));

    Map<CityKey, String> correctMap = new HashMap<>();
    correctMap.put(new CityKey("Paris", 1), "metro");
    String correctLookup = correctMap.get(new CityKey("Paris", 1));

    EqualsOnlyKey brokenA = new EqualsOnlyKey("Paris", 1);
    EqualsOnlyKey brokenB = new EqualsOnlyKey("Paris", 1);
    CityKey correctA = new CityKey("Paris", 1);
    CityKey correctB = new CityKey("Paris", 1);

    return Map.of(
        "equalsWithoutHashCode",
        Map.of(
            "objectsEqual",
            brokenA.equals(brokenB),
            "hashCodesEqual",
            brokenA.hashCode() == brokenB.hashCode(),
            "mapLookup",
            String.valueOf(brokenLookup),
            "lookupSucceeded",
            brokenLookup != null),
        "equalsWithHashCode",
        Map.of(
            "objectsEqual",
            correctA.equals(correctB),
            "hashCodesEqual",
            correctA.hashCode() == correctB.hashCode(),
            "mapLookup",
            String.valueOf(correctLookup),
            "lookupSucceeded",
            correctLookup != null),
        "contract",
        List.of(
            "equal objects must return equal hashCodes",
            "different hashCodes imply the objects are not equal",
            "unequal objects may share a hashCode, which is a collision"),
        "rule",
        "override equals and hashCode together, or HashMap lookups silently fail");
  }
}
