package com.codivora.education.metadata.dto;

public record RetentionView(
    boolean runtimeVisible, String runtimeValue, boolean classRetentionVisible, String detail) {}
