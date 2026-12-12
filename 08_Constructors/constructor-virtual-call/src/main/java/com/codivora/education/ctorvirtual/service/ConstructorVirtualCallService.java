package com.codivora.education.ctorvirtual.service;

import com.codivora.education.ctorvirtual.domain.Sub;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ConstructorVirtualCallService {
  public Map<String, Object> demonstrate() {
    Sub sub = new Sub();
    return Map.of(
        "valueSeenByConstructorViaOverridableCall",
        String.valueOf(sub.nameSeenDuringConstruction()),
        "valueAfterConstructionCompletes",
        sub.currentName(),
        "explanation",
        "super runs before the subclass field initializer, so the overridden method"
            + " observed the default null",
        "rule",
        "call only private, static, or final methods from a constructor");
  }
}
