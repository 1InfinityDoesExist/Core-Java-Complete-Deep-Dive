package com.codivora.education.equality.controller;

import com.codivora.education.equality.service.EqualsHashCodeService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/equality")
public class EqualsHashCodeController {
  private final EqualsHashCodeService service;

  public EqualsHashCodeController(EqualsHashCodeService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
