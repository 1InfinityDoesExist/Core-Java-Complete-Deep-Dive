package com.codivora.education.gcgenerations.dto;

import java.util.List;

public record CollectorView(
    String name,
    String generation,
    List<String> managedPools,
    long collectionCount,
    long collectionTimeMillis) {}
