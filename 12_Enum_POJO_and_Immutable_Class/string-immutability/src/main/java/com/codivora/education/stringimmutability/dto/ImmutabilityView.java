package com.codivora.education.stringimmutability.dto;

import java.util.List;

public record ImmutabilityView(
    String original,
    String transformed,
    boolean originalUnchanged,
    boolean transformIsNewInstance,
    boolean finalClass,
    boolean hashCodeStable,
    List<String> benefits,
    String note) {}
