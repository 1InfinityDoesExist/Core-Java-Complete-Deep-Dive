package com.codivora.education.overload.service;

import com.codivora.education.overload.domain.OverloadTargets.AllCandidates;
import com.codivora.education.overload.domain.OverloadTargets.BoxingVersusVarargs;
import com.codivora.education.overload.domain.OverloadTargets.FixedArityVersusVarargs;
import com.codivora.education.overload.domain.OverloadTargets.WideningVersusBoxing;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class OverloadResolutionService {
  public Map<String, Object> demonstrate() {
    return Map.of(
        "exactBeatsEverything",
        new AllCandidates().pick(1),
        "wideningBeatsBoxing",
        new WideningVersusBoxing().pick(1),
        "boxingBeatsVarargs",
        new BoxingVersusVarargs().pick(1),
        "fixedArityBeatsVarargs",
        new FixedArityVersusVarargs().pick(1, 2),
        "phases",
        List.of(
            "phase 1: exact match and widening primitive conversions",
            "phase 2: also allow autoboxing and unboxing",
            "phase 3: also allow varargs"),
        "ambiguityNote",
        "pick(null) with pick(String) and pick(Integer) does not compile; cast to disambiguate");
  }
}
