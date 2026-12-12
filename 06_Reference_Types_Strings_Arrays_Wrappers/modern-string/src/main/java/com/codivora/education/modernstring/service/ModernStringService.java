package com.codivora.education.modernstring.service;

import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ModernStringService {
  public Map<String, Object> demonstrate() {
    String textBlock =
        """
        { "id": 1, "ok": true }
        """;
    String padded = "  spring  ";
    String multiline = "alpha\nbeta\ngamma";
    List<String> lines = multiline.lines().toList();
    return Map.of(
        "textBlock",
        Map.of("value", textBlock, "lineCount", textBlock.lines().count()),
        "isBlank",
        Map.of(
            "emptyString", "".isBlank(),
            "onlyWhitespace", "   ".isBlank(),
            "hasText", "x".isBlank()),
        "strip",
        Map.of(
            "input", padded,
            "stripped", padded.strip(),
            "stripLeading", padded.stripLeading(),
            "stripTrailing", padded.stripTrailing()),
        "repeat",
        "ab".repeat(3),
        "lines",
        lines,
        "formatted",
        "user=%s id=%d".formatted("neo", 7));
  }
}
