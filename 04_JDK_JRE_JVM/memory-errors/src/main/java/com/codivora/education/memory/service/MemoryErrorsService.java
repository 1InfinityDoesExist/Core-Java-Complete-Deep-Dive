package com.codivora.education.memory.service;

import com.codivora.education.memory.domain.MetaspaceProbe;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class MemoryErrorsService {
  private static final int MAX_CLASSES = 5000;

  public List<Map<String, String>> areasOverview() {
    return List.of(
        orderedMap(
            "area", "JVM Stack (per thread)",
            "holds", "method frames: local variables and return addresses",
            "crashWhenExhausted", "StackOverflowError"),
        orderedMap(
            "area", "Heap (shared)",
            "holds", "every object and array created with new",
            "crashWhenExhausted", "OutOfMemoryError: Java heap space"),
        orderedMap(
            "area", "Metaspace (native, off-heap)",
            "holds", "class metadata since Java 8",
            "crashWhenExhausted", "OutOfMemoryError: Metaspace"));
  }

  public Map<String, Object> stackOverflow() {
    long[] depth = {0};
    String error;
    try {
      descend(depth);
      error = "unexpected: no overflow occurred";
    } catch (StackOverflowError overflow) {
      error = overflow.getClass().getName();
    }
    return Map.of(
        "error",
        error,
        "framesPushedBeforeOverflow",
        depth[0],
        "cause",
        "too-deep recursion; this is about stack depth, not object size",
        "heapAffected",
        false);
  }

  public Map<String, Object> heapExhaustion() {
    String error;
    try {
      long[] oversized = new long[Integer.MAX_VALUE - 2];
      oversized[0] = System.nanoTime();
      error = "unexpected: allocation succeeded with length " + oversized.length;
    } catch (OutOfMemoryError outOfMemory) {
      error = outOfMemory.getClass().getName() + ": " + outOfMemory.getMessage();
    }
    Runtime runtime = Runtime.getRuntime();
    return Map.of(
        "error",
        error,
        "maxHeapBytes",
        runtime.maxMemory(),
        "cause",
        "a single request larger than the max heap fails fast without filling memory");
  }

  public Map<String, Object> metaspaceGrowth(int requestedClasses) {
    int classesToDefine = Math.max(1, Math.min(requestedClasses, MAX_CLASSES));
    byte[] probeBytes = readProbeBytes();
    long usedBefore = metaspaceUsedBytes();
    long loadedBefore = ManagementFactory.getClassLoadingMXBean().getTotalLoadedClassCount();
    List<Class<?>> definedClasses = new ArrayList<>(classesToDefine);
    for (int index = 0; index < classesToDefine; index++) {
      definedClasses.add(new IsolatedDefiningLoader(probeBytes).defineProbe());
    }
    long usedAfter = metaspaceUsedBytes();
    long loadedAfter = ManagementFactory.getClassLoadingMXBean().getTotalLoadedClassCount();
    long distinctClassObjects = definedClasses.stream().distinct().count();
    return Map.of(
        "classesDefined", classesToDefine,
        "distinctClassObjects", distinctClassObjects,
        "metaspaceUsedBeforeBytes", usedBefore,
        "metaspaceUsedAfterBytes", usedAfter,
        "metaspaceGrowthBytes", usedAfter - usedBefore,
        "totalClassesLoadedBefore", loadedBefore,
        "totalClassesLoadedAfter", loadedAfter,
        "cause",
            "each loader defines its own class copy; unbounded growth throws OutOfMemoryError: Metaspace");
  }

  private void descend(long[] depth) {
    depth[0]++;
    descend(depth);
  }

  private long metaspaceUsedBytes() {
    return ManagementFactory.getMemoryPoolMXBeans().stream()
        .filter(pool -> pool.getName().contains("Metaspace"))
        .mapToLong(pool -> pool.getUsage().getUsed())
        .sum();
  }

  private byte[] readProbeBytes() {
    String resource = "/" + MetaspaceProbe.class.getName().replace('.', '/') + ".class";
    try (InputStream input = getClass().getResourceAsStream(resource)) {
      if (input == null) {
        throw new IllegalStateException("metaspace probe class bytes were not found");
      }
      return input.readAllBytes();
    } catch (IOException failure) {
      throw new UncheckedIOException(failure);
    }
  }

  private Map<String, String> orderedMap(String... keyValues) {
    Map<String, String> map = new LinkedHashMap<>();
    for (int index = 0; index < keyValues.length; index += 2) {
      map.put(keyValues[index], keyValues[index + 1]);
    }
    return map;
  }

  private static final class IsolatedDefiningLoader extends ClassLoader {
    private final byte[] bytes;

    IsolatedDefiningLoader(byte[] bytes) {
      this.bytes = bytes;
    }

    Class<?> defineProbe() {
      return defineClass(MetaspaceProbe.class.getName(), bytes, 0, bytes.length);
    }
  }
}
