package com.codivora.education.metadata.controller;

import com.codivora.education.metadata.dto.MetadataView;
import com.codivora.education.metadata.service.RuntimeMetadataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/runtime-metadata")
public class RuntimeMetadataController {
  private final RuntimeMetadataService service;

  public RuntimeMetadataController(RuntimeMetadataService service) {
    this.service = service;
  }

  @GetMapping
  public MetadataView describe() {
    return service.describe();
  }
}
