package com.codivora.education.reflectioncost.service;

import com.codivora.education.reflectioncost.domain.Calculator;
import com.codivora.education.reflectioncost.dto.CostRow;
import com.codivora.education.reflectioncost.dto.CostView;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ReflectionCostService {
  private static final long WARMUP = 200_000L;

  public CostView measure(long iterations) {
    try {
      return run(clamp(iterations));
    } catch (Throwable throwable) {
      throw new IllegalStateException(throwable);
    }
  }

  private CostView run(long iterations) throws Throwable {
    Calculator calculator = new Calculator();
    Method method = Calculator.class.getMethod("increment", int.class);
    method.setAccessible(true);
    MethodType signature = MethodType.methodType(int.class, int.class);
    MethodHandle handle =
        MethodHandles.lookup().findVirtual(Calculator.class, "increment", signature);

    long direct = time(iterations, WARMUP, i -> calculator.increment((int) i));
    long reflective = time(iterations, WARMUP, i -> invoke(method, calculator, (int) i));
    long viaHandle = time(iterations, WARMUP, i -> invokeHandle(handle, calculator, (int) i));

    double directPer = perCall(direct, iterations);
    double reflectivePer = perCall(reflective, iterations);
    double handlePer = perCall(viaHandle, iterations);
    List<CostRow> rows =
        List.of(
            new CostRow("direct call", round(directPer), 1.0),
            new CostRow("Method.invoke", round(reflectivePer), round(reflectivePer / directPer)),
            new CostRow(
                "MethodHandle.invokeExact", round(handlePer), round(handlePer / directPer)));
    return new CostView(
        iterations,
        rows,
        calculator.increment(0),
        "cached, accessible reflection is far slower than a direct call because every invoke boxes"
            + " arguments and performs access checks; a bound MethodHandle sits between the two and"
            + " can approach direct speed once the JIT inlines it; absolute nanoseconds vary by"
            + " machine and warm-up");
  }

  private interface IntBody {
    int apply(long index) throws Throwable;
  }

  private long time(long iterations, long warmup, IntBody body) throws Throwable {
    int sink = 0;
    for (long i = 0; i < warmup; i++) {
      sink += body.apply(i);
    }
    long start = System.nanoTime();
    for (long i = 0; i < iterations; i++) {
      sink += body.apply(i);
    }
    long elapsed = System.nanoTime() - start;
    if (sink == Integer.MIN_VALUE) {
      throw new IllegalStateException("unreachable guard against dead-code elimination");
    }
    return elapsed;
  }

  private int invoke(Method method, Calculator target, int value) {
    try {
      return (int) method.invoke(target, value);
    } catch (ReflectiveOperationException exception) {
      throw new IllegalStateException(exception);
    }
  }

  private int invokeHandle(MethodHandle handle, Calculator target, int value) throws Throwable {
    return (int) handle.invokeExact(target, value);
  }

  private double perCall(long totalNanos, long iterations) {
    return (double) totalNanos / iterations;
  }

  private double round(double value) {
    return Math.round(value * 100.0) / 100.0;
  }

  private long clamp(long iterations) {
    if (iterations < 100_000L) {
      return 100_000L;
    }
    return Math.min(iterations, 20_000_000L);
  }
}
