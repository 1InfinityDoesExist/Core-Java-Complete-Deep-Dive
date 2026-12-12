package com.codivora.education.stringimmutability.dto;

public record PoolView(
    String literal,
    boolean literalsShareInstance,
    boolean runtimeBuiltIsDistinct,
    boolean internMatchesLiteral,
    String note) {}
