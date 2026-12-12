package com.codivora.education.compat.controller;

import com.codivora.education.compat.dto.CompatView;
import com.codivora.education.compat.service.CompatService;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/compat")
public class CompatController {
  private final CompatService service;

  public CompatController(CompatService service) {
    this.service = service;
  }

  @GetMapping
  public CompatView demonstrate(@RequestParam(defaultValue = "100") BigDecimal price) {
    return service.demonstrate(price);
  }
}
