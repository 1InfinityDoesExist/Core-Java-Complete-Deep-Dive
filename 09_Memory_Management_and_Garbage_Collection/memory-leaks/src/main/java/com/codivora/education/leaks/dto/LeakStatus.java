package com.codivora.education.leaks.dto;

public record LeakStatus(
    int cachedPayloads,
    long cachedBytes,
    int registeredListeners,
    int threadLocalBoundThreads,
    long threadLocalRetainedBytes,
    String leakRule,
    String fix) {}
