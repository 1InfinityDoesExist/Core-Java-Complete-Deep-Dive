package com.codivora.education.ctorvirtual.controller;

import com.codivora.education.ctorvirtual.service.ConstructorVirtualCallService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/constructor-virtual-call")
public class ConstructorVirtualCallController {
  private final ConstructorVirtualCallService service;

  public ConstructorVirtualCallController(ConstructorVirtualCallService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
