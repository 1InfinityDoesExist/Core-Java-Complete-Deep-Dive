package com.codivora.education.escape.service;

import com.codivora.education.escape.domain.Point;
import com.sun.management.ThreadMXBean;
import java.lang.management.ManagementFactory;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class EscapeAnalysisService {
  private static final long MIN_ITERATIONS = 100_000L;
  private static final long MAX_ITERATIONS = 50_000_000L;
  private static final int WARMUP_ROUNDS = 50;

  private volatile Point sink;
  private long blackhole;

  public Map<String, Object> compare(long iterations) {
    long bounded = Math.max(MIN_ITERATIONS, Math.min(iterations, MAX_ITERATIONS));
    ThreadMXBean threads = (ThreadMXBean) ManagementFactory.getThreadMXBean();
    long threadId = Thread.currentThread().threadId();

    for (int round = 0; round < WARMUP_ROUNDS; round++) {
      blackhole += nonEscaping(bounded);
      escaping(bounded);
    }

    long beforeNonEscaping = threads.getThreadAllocatedBytes(threadId);
    blackhole += nonEscaping(bounded);
    long nonEscapingBytes = threads.getThreadAllocatedBytes(threadId) - beforeNonEscaping;

    long beforeEscaping = threads.getThreadAllocatedBytes(threadId);
    escaping(bounded);
    long escapingBytes = threads.getThreadAllocatedBytes(threadId) - beforeEscaping;

    boolean eliminated = escapingBytes > 0 && nonEscapingBytes * 4 < escapingBytes;
    return Map.of(
        "iterations",
        bounded,
        "nonEscapingAllocatedBytes",
        nonEscapingBytes,
        "escapingAllocatedBytes",
        escapingBytes,
        "blackhole",
        blackhole,
        "interpretation",
        eliminated
            ? "the non-escaping object was scalar-replaced by the C2 JIT: near-zero heap allocation"
            : "call again so C2 can warm up; non-escaping allocation should collapse toward zero");
  }

  private long nonEscaping(long iterations) {
    long sum = 0;
    for (long index = 0; index < iterations; index++) {
      Point point = new Point(index, index * 31);
      sum += point.x() + point.y();
    }
    return sum;
  }

  private void escaping(long iterations) {
    for (long index = 0; index < iterations; index++) {
      sink = new Point(index, index * 31);
    }
  }
}
