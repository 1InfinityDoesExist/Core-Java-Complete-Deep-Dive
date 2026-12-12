package com.codivora.education.demeter.controller;

import com.codivora.education.demeter.service.LawOfDemeterService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/law-of-demeter")
public class LawOfDemeterController {
  private final LawOfDemeterService service;

  public LawOfDemeterController(LawOfDemeterService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
