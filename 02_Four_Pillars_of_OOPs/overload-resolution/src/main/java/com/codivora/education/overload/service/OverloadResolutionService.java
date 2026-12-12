package com.codivora.education.overload.service;

import com.codivora.education.overload.domain.OverloadResolver;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class OverloadResolutionService {
  private final OverloadResolver resolver = new OverloadResolver();

  public Map<String, Object> demonstrate() {
    Map<String, Object> fullLadder = new LinkedHashMap<>();
    fullLadder.put("call", "prefer(1)");
    fullLadder.put("chosen", resolver.prefer(1));
    fullLadder.put("rule", "widening beats boxing beats varargs");

    Map<String, Object> withoutWidening = new LinkedHashMap<>();
    withoutWidening.put("call", "withoutWidening(1)");
    withoutWidening.put("chosen", resolver.withoutWidening(1));
    withoutWidening.put("rule", "with no widening candidate, boxing beats varargs");

    Map<String, Object> result = new LinkedHashMap<>();
    result.put("fullLadderScenario", fullLadder);
    result.put("withoutWideningScenario", withoutWidening);
    return result;
  }
}
