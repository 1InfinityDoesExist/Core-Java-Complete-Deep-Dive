package com.codivora.education.metadata.dto;

import java.util.List;

public record GenericTypeView(String member, String rawType, List<String> typeArguments) {}
