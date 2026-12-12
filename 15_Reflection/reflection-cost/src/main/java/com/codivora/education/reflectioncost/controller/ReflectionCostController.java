package com.codivora.education.reflectioncost.controller;

import com.codivora.education.reflectioncost.dto.CostView;
import com.codivora.education.reflectioncost.service.ReflectionCostService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reflection-cost")
public class ReflectionCostController {
  private final ReflectionCostService service;

  public ReflectionCostController(ReflectionCostService service) {
    this.service = service;
  }

  @GetMapping
  public CostView measure(@RequestParam(defaultValue = "2000000") long iterations) {
    return service.measure(iterations);
  }
}
