package com.codivora.education.strengths.controller;

import com.codivora.education.strengths.service.ReferenceStrengthsService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reference-strengths")
public class ReferenceStrengthsController {
  private final ReferenceStrengthsService service;

  public ReferenceStrengthsController(ReferenceStrengthsService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() throws InterruptedException {
    return service.demonstrate();
  }
}
