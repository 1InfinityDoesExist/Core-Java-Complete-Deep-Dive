package com.codivora.education.lambdaanon.dto;

public record InstanceView(
    String kind,
    String runtimeClass,
    boolean hidden,
    boolean synthetic,
    boolean anonymousClass,
    boolean classFileOnDisk,
    boolean instanceReused) {}
