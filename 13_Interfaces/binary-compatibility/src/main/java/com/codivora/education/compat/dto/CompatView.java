package com.codivora.education.compat.dto;

import java.util.List;

public record CompatView(List<RuleResult> rules, List<MethodKind> contract, String note) {}
