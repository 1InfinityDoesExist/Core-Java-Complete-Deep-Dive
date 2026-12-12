package com.codivora.education.compat.domain;

import java.math.BigDecimal;

public final class TieredDiscount implements PricingRule {
  private final BigDecimal rate;

  public TieredDiscount(BigDecimal rate) {
    this.rate = rate;
  }

  @Override
  public BigDecimal apply(BigDecimal price) {
    return price.multiply(BigDecimal.ONE.subtract(rate));
  }

  @Override
  public String describe() {
    return "tiered rule overriding the newer default";
  }
}
