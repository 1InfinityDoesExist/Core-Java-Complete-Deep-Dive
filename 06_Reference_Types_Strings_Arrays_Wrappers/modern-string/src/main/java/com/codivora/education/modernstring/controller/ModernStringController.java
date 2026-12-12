package com.codivora.education.modernstring.controller;

import com.codivora.education.modernstring.service.ModernStringService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/modern-string")
public class ModernStringController {
  private final ModernStringService service;

  public ModernStringController(ModernStringService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
