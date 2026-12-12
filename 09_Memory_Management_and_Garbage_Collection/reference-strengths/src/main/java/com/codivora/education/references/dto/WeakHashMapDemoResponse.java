package com.codivora.education.references.dto;

public record WeakHashMapDemoResponse(
    int insertedEntries,
    int weakMapSizeWhileKeysReferenced,
    int strongMapSizeWhileKeysReferenced,
    int weakMapSizeAfterKeysDropped,
    int strongMapSizeAfterKeysDropped,
    boolean weakMapEvictedKeys,
    String contract) {}
