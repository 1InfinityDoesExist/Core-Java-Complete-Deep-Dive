package com.codivora.education.metadata.dto;

public record AccessCheck(
    String target, boolean canAccessBefore, boolean trySetAccessible, boolean canAccessAfter) {}
