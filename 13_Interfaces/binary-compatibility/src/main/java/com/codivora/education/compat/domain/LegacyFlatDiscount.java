package com.codivora.education.compat.domain;

import java.math.BigDecimal;

public final class LegacyFlatDiscount implements PricingRule {
  private final BigDecimal amount;

  public LegacyFlatDiscount(BigDecimal amount) {
    this.amount = amount;
  }

  @Override
  public BigDecimal apply(BigDecimal price) {
    return price.subtract(amount).max(BigDecimal.ZERO);
  }
}
