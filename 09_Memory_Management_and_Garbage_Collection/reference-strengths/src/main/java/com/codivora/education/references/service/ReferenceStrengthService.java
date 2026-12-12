package com.codivora.education.references.service;

import com.codivora.education.references.domain.TrackedPayload;
import com.codivora.education.references.dto.ReferenceDemoResponse;
import com.codivora.education.references.dto.ReferenceTypeView;
import com.codivora.education.references.dto.WeakHashMapDemoResponse;
import com.codivora.education.references.exception.UnknownReferenceTypeException;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.springframework.stereotype.Service;

@Service
public class ReferenceStrengthService {
  private static final int WEAK_MAP_ENTRIES = 500;
  private static final int WEAK_MAP_GC_ATTEMPTS = 10;
  private final Map<String, ReferenceTypeView> referenceTypes =
      Map.of(
          "strong",
          new ReferenceTypeView(
              "strong",
              "yes",
              "normal program objects",
              "the referent remains reachable while the strong reference is reachable"),
          "soft",
          new ReferenceTypeView(
              "soft",
              "until the JVM needs memory",
              "memory-sensitive caches",
              "the collector may clear it before throwing a heap OutOfMemoryError"),
          "weak",
          new ReferenceTypeView(
              "weak",
              "no",
              "canonical maps and metadata",
              "the collector clears it after the referent becomes weakly reachable"),
          "phantom",
          new ReferenceTypeView(
              "phantom",
              "no",
              "post-mortem cleanup notification",
              "get always returns null and a ReferenceQueue communicates readiness"));

  public ReferenceDemoResponse demonstrate() {
    TrackedPayload strong = new TrackedPayload("reachable");
    SoftReference<TrackedPayload> soft = new SoftReference<>(strong);
    ReferenceQueue<TrackedPayload> weakQueue = new ReferenceQueue<>();
    WeakReference<TrackedPayload> weak = new WeakReference<>(strong, weakQueue);
    ReferenceQueue<TrackedPayload> phantomQueue = new ReferenceQueue<>();
    PhantomReference<TrackedPayload> phantom = new PhantomReference<>(strong, phantomQueue);

    boolean strongReadable = strong.value().equals("reachable");
    boolean softInitiallyReadable = soft.get() != null;
    soft.clear();
    boolean softAfterClearReadable = soft.get() != null;
    boolean weakInitiallyReadable = weak.get() != null;
    weak.clear();
    boolean weakAfterClearReadable = weak.get() != null;
    weak.enqueue();
    boolean weakObservedOnQueue = weakQueue.poll() == weak;
    boolean phantomAlwaysNull = phantom.get() == null;
    phantom.enqueue();
    boolean phantomObservedOnQueue = phantomQueue.poll() == phantom;

    return new ReferenceDemoResponse(
        strongReadable,
        softInitiallyReadable,
        softAfterClearReadable,
        weakInitiallyReadable,
        weakAfterClearReadable,
        weakObservedOnQueue,
        phantomAlwaysNull,
        phantomObservedOnQueue,
        "clear and enqueue are explicit here; real GC timing is intentionally not asserted");
  }

  public WeakHashMapDemoResponse demonstrateWeakHashMap() {
    Map<TrackedPayload, String> weakKeyed = new WeakHashMap<>();
    Map<TrackedPayload, String> strongKeyed = new HashMap<>();
    List<TrackedPayload> weakKeys = new ArrayList<>();
    for (int i = 0; i < WEAK_MAP_ENTRIES; i++) {
      TrackedPayload weakKey = new TrackedPayload("weak-key-" + i);
      weakKeys.add(weakKey);
      weakKeyed.put(weakKey, "value-" + i);
      strongKeyed.put(new TrackedPayload("strong-key-" + i), "value-" + i);
    }
    int weakSizeWhileReferenced = weakKeyed.size();
    int strongSizeWhileReferenced = strongKeyed.size();
    weakKeys.clear();
    int weakSizeAfterDrop = awaitEviction(weakKeyed, weakSizeWhileReferenced);
    int strongSizeAfterDrop = strongKeyed.size();
    return new WeakHashMapDemoResponse(
        WEAK_MAP_ENTRIES,
        weakSizeWhileReferenced,
        strongSizeWhileReferenced,
        weakSizeAfterDrop,
        strongSizeAfterDrop,
        weakSizeAfterDrop < weakSizeWhileReferenced,
        "a WeakHashMap holds its keys weakly, so once the last strong reference to a key is "
            + "dropped the collector reclaims it and the map removes that entry automatically; a "
            + "HashMap holds keys strongly, so it pins every entry and never shrinks on its own");
  }

  private int awaitEviction(Map<TrackedPayload, String> weakKeyed, int initialSize) {
    for (int attempt = 0;
        attempt < WEAK_MAP_GC_ATTEMPTS && weakKeyed.size() == initialSize;
        attempt++) {
      System.gc();
      try {
        Thread.sleep(20);
      } catch (InterruptedException interrupted) {
        Thread.currentThread().interrupt();
        break;
      }
    }
    return weakKeyed.size();
  }

  public List<ReferenceTypeView> types() {
    return referenceTypes.values().stream()
        .sorted(Comparator.comparing(ReferenceTypeView::type))
        .toList();
  }

  public ReferenceTypeView type(String requestedType) {
    String normalized = requestedType.trim().toLowerCase(Locale.ROOT);
    ReferenceTypeView type = referenceTypes.get(normalized);
    if (type == null) {
      throw new UnknownReferenceTypeException(requestedType);
    }
    return type;
  }
}
