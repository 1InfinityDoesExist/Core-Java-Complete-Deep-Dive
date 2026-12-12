package com.codivora.education.varkinds.controller;

import com.codivora.education.varkinds.service.VariableKindsService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/variable-kinds")
public class VariableKindsController {
  private final VariableKindsService service;

  public VariableKindsController(VariableKindsService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
