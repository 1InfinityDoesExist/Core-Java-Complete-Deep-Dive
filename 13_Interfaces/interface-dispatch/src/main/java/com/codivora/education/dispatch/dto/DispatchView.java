package com.codivora.education.dispatch.dto;

import java.util.List;

public record DispatchView(
    List<MethodDispatch> bytecode,
    int viaInterfaceResult,
    int viaClassResult,
    String explanation) {}
