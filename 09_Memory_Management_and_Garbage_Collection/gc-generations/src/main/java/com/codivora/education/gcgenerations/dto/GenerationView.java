package com.codivora.education.gcgenerations.dto;

public record GenerationView(
    String generation,
    String poolName,
    String poolType,
    long usedBytes,
    long committedBytes,
    long maxBytes) {}
