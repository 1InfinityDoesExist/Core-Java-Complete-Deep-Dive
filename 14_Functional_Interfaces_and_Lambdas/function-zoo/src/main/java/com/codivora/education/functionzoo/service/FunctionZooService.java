package com.codivora.education.functionzoo.service;

import com.codivora.education.functionzoo.dto.FunctionRequest;
import com.codivora.education.functionzoo.dto.FunctionView;
import com.codivora.education.functionzoo.dto.ZooEntry;
import com.codivora.education.functionzoo.exception.InvalidFunctionRequestException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.function.UnaryOperator;
import org.springframework.stereotype.Service;

@Service
public class FunctionZooService {
  public FunctionView run(FunctionRequest request) {
    validate(request);
    Function<String, String> trim = String::strip;
    Function<String, String> upper = value -> value.toUpperCase(Locale.ROOT);
    Function<String, String> transform = trim.andThen(upper);
    Predicate<String> notEmpty = value -> !value.isEmpty();
    Predicate<String> shortEnough = value -> value.length() <= request.maximumLength();
    Predicate<String> accepted = notEmpty.and(shortEnough);
    List<String> consumed = new ArrayList<>();
    Consumer<String> observer = consumed::add;
    ToIntFunction<String> length = String::length;
    List<String> transformed =
        request.values().stream().map(transform).filter(accepted).peek(observer).toList();
    List<Integer> lengths = transformed.stream().mapToInt(length).boxed().toList();
    Supplier<String> summary = () -> "accepted " + transformed.size() + " values";
    return new FunctionView(
        transformed,
        List.copyOf(consumed),
        lengths,
        summary.get(),
        zoo(),
        "Function.andThen transforms; Predicate.and filters; Consumer observes; Supplier defers");
  }

  private List<ZooEntry> zoo() {
    BiFunction<String, Integer, String> repeat = (text, times) -> text.repeat(times);
    UnaryOperator<String> shout = value -> value + "!";
    BinaryOperator<String> longer = BinaryOperator.maxBy(Comparator.comparingInt(String::length));
    Predicate<String> blank = String::isBlank;
    Function<Integer, Integer> increment = value -> value + 1;
    Function<Integer, Integer> doubler = value -> value * 2;
    IntUnaryOperator square = value -> value * value;
    IntBinaryOperator sum = Integer::sum;
    IntPredicate even = value -> value % 2 == 0;
    ToIntFunction<String> length = String::length;
    return List.of(
        new ZooEntry("BiFunction<T,U,R>", "(text, n) -> text.repeat(n)", repeat.apply("ab", 3)),
        new ZooEntry("UnaryOperator<T>", "value -> value + \"!\"", shout.apply("go")),
        new ZooEntry(
            "BinaryOperator<T>", "maxBy(comparingInt(length))", longer.apply("short", "longer")),
        new ZooEntry(
            "Predicate<T>.negate",
            "blank.negate().test(\"x\")",
            String.valueOf(blank.negate().test("x"))),
        new ZooEntry(
            "Function.andThen",
            "increment.andThen(doubler)(3)",
            String.valueOf(increment.andThen(doubler).apply(3))),
        new ZooEntry(
            "Function.compose",
            "increment.compose(doubler)(3)",
            String.valueOf(increment.compose(doubler).apply(3))),
        new ZooEntry(
            "IntUnaryOperator", "value -> value * value", String.valueOf(square.applyAsInt(6))),
        new ZooEntry("IntBinaryOperator", "Integer::sum", String.valueOf(sum.applyAsInt(4, 5))),
        new ZooEntry("IntPredicate", "value -> value % 2 == 0", String.valueOf(even.test(10))),
        new ZooEntry(
            "ToIntFunction<T>", "String::length", String.valueOf(length.applyAsInt("zoo"))));
  }

  private void validate(FunctionRequest request) {
    if (request == null || request.values() == null) {
      throw new InvalidFunctionRequestException("values are required");
    }
    if (request.maximumLength() < 1) {
      throw new InvalidFunctionRequestException("maximumLength must be positive");
    }
    if (request.values().stream().anyMatch(value -> value == null)) {
      throw new InvalidFunctionRequestException("values must not contain null");
    }
  }
}
