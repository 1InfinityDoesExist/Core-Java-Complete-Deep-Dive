package com.codivora.education.lambdaanon.dto;

import java.util.List;

public record LambdaAnonymousView(
    String sharedBehavior, List<InstanceView> implementations, String note) {}
