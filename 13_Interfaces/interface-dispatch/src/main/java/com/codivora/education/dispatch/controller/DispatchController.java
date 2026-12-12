package com.codivora.education.dispatch.controller;

import com.codivora.education.dispatch.dto.DispatchView;
import com.codivora.education.dispatch.service.DispatchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dispatch")
public class DispatchController {
  private final DispatchService service;

  public DispatchController(DispatchService service) {
    this.service = service;
  }

  @GetMapping
  public DispatchView inspect() {
    return service.inspect();
  }
}
