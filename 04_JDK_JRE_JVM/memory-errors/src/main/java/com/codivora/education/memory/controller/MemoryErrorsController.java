package com.codivora.education.memory.controller;

import com.codivora.education.memory.service.MemoryErrorsService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/memory")
public class MemoryErrorsController {
  private final MemoryErrorsService service;

  public MemoryErrorsController(MemoryErrorsService service) {
    this.service = service;
  }

  @GetMapping("/areas")
  public List<Map<String, String>> areas() {
    return service.areasOverview();
  }

  @GetMapping("/stack-overflow")
  public Map<String, Object> stackOverflow() {
    return service.stackOverflow();
  }

  @GetMapping("/heap")
  public Map<String, Object> heap() {
    return service.heapExhaustion();
  }

  @GetMapping("/metaspace")
  public Map<String, Object> metaspace(@RequestParam(defaultValue = "2000") int classes) {
    return service.metaspaceGrowth(classes);
  }
}
