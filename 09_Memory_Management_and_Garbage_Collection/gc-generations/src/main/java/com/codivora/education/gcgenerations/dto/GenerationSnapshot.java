package com.codivora.education.gcgenerations.dto;

import java.time.Instant;
import java.util.List;

public record GenerationSnapshot(
    Instant timestamp,
    List<GenerationView> young,
    List<GenerationView> old,
    List<GenerationView> other,
    String lifecycle) {}
