package com.codivora.education.leaks.repository;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.stereotype.Repository;

@Repository
public class ThreadLocalContextRepository {
  private static final ThreadLocal<byte[]> CONTEXT = new ThreadLocal<>();
  private static final ConcurrentMap<String, Integer> RETAINED_KILOBYTES =
      new ConcurrentHashMap<>();

  public String bind(int kilobytes) {
    String thread = Thread.currentThread().getName();
    CONTEXT.set(new byte[Math.multiplyExact(kilobytes, 1024)]);
    RETAINED_KILOBYTES.put(thread, kilobytes);
    return thread;
  }

  public boolean clear() {
    String thread = Thread.currentThread().getName();
    CONTEXT.remove();
    return RETAINED_KILOBYTES.remove(thread) != null;
  }

  public boolean boundOnCurrentThread() {
    return CONTEXT.get() != null;
  }

  public int boundThreads() {
    return RETAINED_KILOBYTES.size();
  }

  public long retainedBytes() {
    return RETAINED_KILOBYTES.values().stream()
        .mapToLong(kilobytes -> (long) kilobytes * 1024)
        .sum();
  }
}
