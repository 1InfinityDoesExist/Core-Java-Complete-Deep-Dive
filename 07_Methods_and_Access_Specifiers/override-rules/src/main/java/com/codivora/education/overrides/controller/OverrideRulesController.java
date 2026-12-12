package com.codivora.education.overrides.controller;

import com.codivora.education.overrides.service.OverrideRulesService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/override-rules")
public class OverrideRulesController {
  private final OverrideRulesService service;

  public OverrideRulesController(OverrideRulesService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
