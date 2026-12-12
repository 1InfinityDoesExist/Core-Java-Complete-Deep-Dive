package com.codivora.education.nestmates.controller;

import com.codivora.education.nestmates.dto.InnerStaticView;
import com.codivora.education.nestmates.dto.NestView;
import com.codivora.education.nestmates.dto.PrivateAccessView;
import com.codivora.education.nestmates.service.NestmateService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/nestmates")
public class NestmateController {
  private final NestmateService service;

  public NestmateController(NestmateService service) {
    this.service = service;
  }

  @GetMapping("/nest")
  public NestView nest() {
    return service.nest();
  }

  @GetMapping("/private-access")
  public PrivateAccessView privateAccess() {
    return service.privateAccess();
  }

  @GetMapping("/inner-statics")
  public InnerStaticView innerStatics() {
    return service.innerStatics();
  }
}
