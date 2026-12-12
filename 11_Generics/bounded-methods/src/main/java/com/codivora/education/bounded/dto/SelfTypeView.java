package com.codivora.education.bounded.dto;

import java.util.List;

public record SelfTypeView(
    List<String> steps,
    String chainedReturnType,
    boolean returnsMostDerivedType,
    String recursiveBound) {}
