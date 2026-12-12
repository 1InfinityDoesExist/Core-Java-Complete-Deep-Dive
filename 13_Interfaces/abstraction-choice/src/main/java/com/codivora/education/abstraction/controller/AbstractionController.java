package com.codivora.education.abstraction.controller;

import com.codivora.education.abstraction.dto.AbstractionView;
import com.codivora.education.abstraction.service.AbstractionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/abstraction")
public class AbstractionController {
  private final AbstractionService service;

  public AbstractionController(AbstractionService service) {
    this.service = service;
  }

  @GetMapping
  public AbstractionView compare(@RequestParam(defaultValue = "welcome aboard") String message) {
    return service.demonstrate(message);
  }
}
