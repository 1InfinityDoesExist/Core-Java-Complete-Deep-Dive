package com.codivora.education.overload.controller;

import com.codivora.education.overload.service.OverloadResolutionService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/overload-resolution")
public class OverloadResolutionController {
  private final OverloadResolutionService service;

  public OverloadResolutionController(OverloadResolutionService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
