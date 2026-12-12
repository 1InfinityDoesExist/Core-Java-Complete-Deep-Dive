package com.codivora.education.compat.domain;

import java.math.BigDecimal;

public interface PricingRule {
  BigDecimal apply(BigDecimal price);

  default String describe() {
    return "generic pricing rule";
  }
}
