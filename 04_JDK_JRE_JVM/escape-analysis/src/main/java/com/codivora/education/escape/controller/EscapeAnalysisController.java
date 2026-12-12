package com.codivora.education.escape.controller;

import com.codivora.education.escape.service.EscapeAnalysisService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/escape")
public class EscapeAnalysisController {
  private final EscapeAnalysisService service;

  public EscapeAnalysisController(EscapeAnalysisService service) {
    this.service = service;
  }

  @GetMapping("/compare")
  public Map<String, Object> compare(@RequestParam(defaultValue = "1000000") long iterations) {
    return service.compare(iterations);
  }
}
