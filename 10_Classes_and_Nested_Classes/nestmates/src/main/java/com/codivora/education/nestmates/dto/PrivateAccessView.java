package com.codivora.education.nestmates.dto;

import java.util.List;

public record PrivateAccessView(
    String innerReadOfOuterPrivateField,
    List<String> syntheticBridgeMethods,
    boolean noBridgeMethodsGenerated,
    String note) {}
