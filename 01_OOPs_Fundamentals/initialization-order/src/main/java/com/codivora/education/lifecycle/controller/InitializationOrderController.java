package com.codivora.education.lifecycle.controller;

import com.codivora.education.lifecycle.service.InitializationOrderService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/initialization-order")
public class InitializationOrderController {
  private final InitializationOrderService service;

  public InitializationOrderController(InitializationOrderService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
