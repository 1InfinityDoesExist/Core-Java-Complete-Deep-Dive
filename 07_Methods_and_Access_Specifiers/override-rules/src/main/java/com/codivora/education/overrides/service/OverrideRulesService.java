package com.codivora.education.overrides.service;

import com.codivora.education.overrides.domain.Animal;
import com.codivora.education.overrides.domain.Dog;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class OverrideRulesService {
  public Map<String, Object> demonstrate() {
    Animal asAnimal = new Dog();
    Animal offspring = asAnimal.reproduce();
    return Map.of(
        "covariantReturn",
        Map.of(
            "declaredReturnType",
            "Animal",
            "actualRuntimeType",
            offspring.getClass().getSimpleName()),
        "instanceOverride",
        Map.of(
            "declaredType", "Animal",
            "actualType", "Dog",
            "kindResolvedAtRuntime", asAnimal.kind()),
        "staticHiding",
        Map.of(
            "throughAnimalClass", Animal.category(),
            "throughDogClass", Dog.category(),
            "note", "static methods are hidden and resolved by declared type, not overridden"),
        "overrideDirections",
        List.of(
            "return type may narrow to a subtype (covariant returns)",
            "checked exceptions may only be dropped or narrowed",
            "access may only widen, for example protected to public",
            "static methods are hidden by declared type, never overridden"));
  }
}
