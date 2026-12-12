package com.codivora.education.strengths.service;

import java.lang.ref.Cleaner;
import java.lang.ref.SoftReference;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.springframework.stereotype.Service;

@Service
public class ReferenceStrengthsService {
  private static final int GC_ATTEMPTS = 50;
  private static final long GC_PAUSE_MILLIS = 20;

  private final Cleaner cleaner = Cleaner.create();

  public Map<String, Object> demonstrate() throws InterruptedException {
    return Map.of(
        "strengthLadder", strengthLadder(),
        "weakHashMapEviction", weakHashMapEviction(),
        "softReference", softReference(),
        "cleaner", cleanerReplacesFinalizer());
  }

  private List<Map<String, String>> strengthLadder() {
    return List.of(
        Map.of(
            "strength",
            "strong",
            "behaviour",
            "never collected while reachable",
            "useCase",
            "normal references"),
        Map.of(
            "strength",
            "soft",
            "behaviour",
            "cleared only under memory pressure",
            "useCase",
            "memory-sensitive caches"),
        Map.of(
            "strength",
            "weak",
            "behaviour",
            "cleared at the next GC",
            "useCase",
            "WeakHashMap canonical maps"),
        Map.of(
            "strength",
            "phantom",
            "behaviour",
            "get always null, enqueued after collection",
            "useCase",
            "post-mortem cleanup"));
  }

  private Map<String, Object> weakHashMapEviction() throws InterruptedException {
    Map<Object, String> map = new WeakHashMap<>();
    Object retainedKey = new Object();
    map.put(retainedKey, "kept");
    map.put(new Object(), "evicted");
    int sizeBefore = map.size();
    for (int attempt = 0; attempt < GC_ATTEMPTS && map.size() > 1; attempt++) {
      System.gc();
      Thread.sleep(GC_PAUSE_MILLIS);
    }
    return Map.of(
        "sizeBefore", sizeBefore,
        "sizeAfter", map.size(),
        "retainedKeyStillPresent", map.containsKey(retainedKey));
  }

  private Map<String, Object> softReference() {
    SoftReference<byte[]> soft = new SoftReference<>(new byte[1024]);
    return Map.of(
        "presentWhileMemoryIsAvailable",
        soft.get() != null,
        "note",
        "a soft reference is cleared only when the JVM is close to OutOfMemoryError");
  }

  private Map<String, Object> cleanerReplacesFinalizer() throws InterruptedException {
    AtomicBoolean cleanupRan = new AtomicBoolean(false);
    Object resource = new Object();
    cleaner.register(resource, () -> cleanupRan.set(true));
    resource = null;
    for (int attempt = 0; attempt < GC_ATTEMPTS && !cleanupRan.get(); attempt++) {
      System.gc();
      Thread.sleep(GC_PAUSE_MILLIS);
    }
    return Map.of(
        "cleanupRan",
        cleanupRan.get(),
        "note",
        "Cleaner runs the action after the object is unreachable and replaces finalize");
  }
}
