package com.codivora.education.lambdaanon.controller;

import com.codivora.education.lambdaanon.dto.LambdaAnonymousView;
import com.codivora.education.lambdaanon.service.LambdaVsAnonymousService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lambda-vs-anonymous")
public class LambdaVsAnonymousController {
  private final LambdaVsAnonymousService service;

  public LambdaVsAnonymousController(LambdaVsAnonymousService service) {
    this.service = service;
  }

  @GetMapping
  public LambdaAnonymousView compare() {
    return service.compare();
  }
}
