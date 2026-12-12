package com.codivora.education.gcgenerations.controller;

import com.codivora.education.gcgenerations.dto.AllocationResult;
import com.codivora.education.gcgenerations.dto.CollectorCatalogEntry;
import com.codivora.education.gcgenerations.dto.CollectorView;
import com.codivora.education.gcgenerations.dto.GenerationSnapshot;
import com.codivora.education.gcgenerations.service.GcObservationService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gc")
public class GcObservationController {
  private final GcObservationService service;

  public GcObservationController(GcObservationService service) {
    this.service = service;
  }

  @GetMapping("/collectors")
  public List<CollectorView> collectors() {
    return service.activeCollectors();
  }

  @GetMapping("/collectors/catalog")
  public List<CollectorCatalogEntry> catalog() {
    return service.catalog();
  }

  @GetMapping("/generations")
  public GenerationSnapshot generations() {
    return service.generations();
  }

  @PostMapping("/allocate")
  public AllocationResult allocate(
      @RequestParam(defaultValue = "20000") int arrays,
      @RequestParam(defaultValue = "4") int kilobytes) {
    return service.allocateShortLived(arrays, kilobytes);
  }
}
