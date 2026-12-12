package com.codivora.education.compat.service;

import com.codivora.education.compat.domain.LegacyFlatDiscount;
import com.codivora.education.compat.domain.PricingRule;
import com.codivora.education.compat.domain.TieredDiscount;
import com.codivora.education.compat.dto.CompatView;
import com.codivora.education.compat.dto.MethodKind;
import com.codivora.education.compat.dto.RuleResult;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CompatService {
  public CompatView demonstrate(BigDecimal price) {
    List<PricingRule> rules =
        List.of(
            new LegacyFlatDiscount(new BigDecimal("15")),
            new TieredDiscount(new BigDecimal("0.1")));
    List<RuleResult> results = rules.stream().map(rule -> evaluate(rule, price)).toList();
    List<MethodKind> contract =
        Arrays.stream(PricingRule.class.getDeclaredMethods())
            .map(this::classify)
            .sorted(Comparator.comparing(MethodKind::method))
            .toList();
    return new CompatView(
        results,
        contract,
        "the default method describe() was added after LegacyFlatDiscount was written, yet the"
            + " legacy rule still compiles and inherits a working body; adding a default is source"
            + " and binary compatible, whereas adding an abstract method would make old"
            + " implementers throw AbstractMethodError");
  }

  private RuleResult evaluate(PricingRule rule, BigDecimal price) {
    return new RuleResult(
        rule.getClass().getSimpleName(),
        rule.describe(),
        !declaresDescribe(rule),
        rule.apply(price));
  }

  private boolean declaresDescribe(PricingRule rule) {
    try {
      rule.getClass().getDeclaredMethod("describe");
      return true;
    } catch (NoSuchMethodException exception) {
      return false;
    }
  }

  private MethodKind classify(Method method) {
    String kind =
        method.isDefault()
            ? "default"
            : Modifier.isAbstract(method.getModifiers()) ? "abstract" : "static";
    return new MethodKind(method.getName(), kind);
  }
}
