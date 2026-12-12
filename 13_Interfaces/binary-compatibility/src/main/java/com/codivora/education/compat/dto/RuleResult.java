package com.codivora.education.compat.dto;

import java.math.BigDecimal;

public record RuleResult(
    String rule, String describe, boolean describeInherited, BigDecimal appliedPrice) {}
