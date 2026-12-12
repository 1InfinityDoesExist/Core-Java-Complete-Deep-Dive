package com.codivora.education.varkinds.service;

import com.codivora.education.varkinds.domain.DefaultsHolder;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class VariableKindsService {
  public Map<String, Object> demonstrate() {
    return Map.of(
        "fieldDefaults",
        new DefaultsHolder().uninitializedDefaults(),
        "variableKinds",
        List.of(
            Map.of(
                "kind", "local",
                "livesIn", "method stack frame",
                "lifetime", "until the method returns",
                "hasDefault", false),
            Map.of(
                "kind", "instance",
                "livesIn", "the object on the heap",
                "lifetime", "as long as the object",
                "hasDefault", true),
            Map.of(
                "kind", "static",
                "livesIn", "class metadata in Metaspace",
                "lifetime", "as long as the class is loaded",
                "hasDefault", true),
            Map.of(
                "kind", "parameter",
                "livesIn", "method stack frame",
                "lifetime", "the duration of the call",
                "hasDefault", false)),
        "definiteAssignment",
        "fields are zero-filled at allocation so a read is always safe; a local read before"
            + " assignment on any path is a compile error under JLS definite assignment");
  }
}
