package com.codivora.education.abstraction.domain;

import java.util.List;
import java.util.stream.IntStream;

public interface Retryable {
  default long backoffMillis(int attempt) {
    return capped(attempt, 1000L);
  }

  default List<Long> backoffSchedule(int attempts) {
    return IntStream.rangeClosed(1, attempts).mapToLong(this::backoffMillis).boxed().toList();
  }

  static long capped(int attempt, long cap) {
    return Math.min(cap, attempt * 200L);
  }
}
