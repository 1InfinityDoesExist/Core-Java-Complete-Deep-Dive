package com.codivora.education.stringimmutability.controller;

import com.codivora.education.stringimmutability.dto.ImmutabilityView;
import com.codivora.education.stringimmutability.dto.PoolView;
import com.codivora.education.stringimmutability.service.StringImmutabilityService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/strings")
public class StringImmutabilityController {
  private final StringImmutabilityService service;

  public StringImmutabilityController(StringImmutabilityService service) {
    this.service = service;
  }

  @GetMapping("/pool")
  public PoolView pool() {
    return service.pool();
  }

  @GetMapping("/immutability")
  public ImmutabilityView immutability() {
    return service.immutability();
  }
}
