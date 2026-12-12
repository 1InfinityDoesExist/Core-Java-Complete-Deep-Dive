package com.codivora.education.metadata.dto;

import java.util.List;

public record MetadataView(
    List<GenericTypeView> generics,
    RetentionView retention,
    List<AccessCheck> access,
    String note) {}
