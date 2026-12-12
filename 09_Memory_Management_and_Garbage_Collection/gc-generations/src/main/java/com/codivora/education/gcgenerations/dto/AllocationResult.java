package com.codivora.education.gcgenerations.dto;

public record AllocationResult(
    int requestedArrays,
    int kilobytesEach,
    long totalChurnBytes,
    long youngCollectionsBefore,
    long youngCollectionsAfter,
    long youngCollectionsTriggered,
    String note) {}
