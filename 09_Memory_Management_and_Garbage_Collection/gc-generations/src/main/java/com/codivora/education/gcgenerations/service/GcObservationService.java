package com.codivora.education.gcgenerations.service;

import com.codivora.education.gcgenerations.dto.AllocationResult;
import com.codivora.education.gcgenerations.dto.CollectorCatalogEntry;
import com.codivora.education.gcgenerations.dto.CollectorView;
import com.codivora.education.gcgenerations.dto.GenerationSnapshot;
import com.codivora.education.gcgenerations.dto.GenerationView;
import com.codivora.education.gcgenerations.exception.InvalidAllocationRequestException;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryPoolMXBean;
import java.lang.management.MemoryUsage;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GcObservationService {
  private static final int MAX_ARRAYS = 200_000;
  private static final int MAX_KILOBYTES = 1_024;
  private static final long MAX_TOTAL_BYTES = 512L * 1024 * 1024;
  private static final int BYTES_PER_KILOBYTE = 1_024;

  private static final List<CollectorCatalogEntry> CATALOG =
      List.of(
          new CollectorCatalogEntry(
              "Serial",
              "-XX:+UseSerialGC",
              "single-threaded and simple",
              "small heaps or a single core",
              "100ms to several seconds"),
          new CollectorCatalogEntry(
              "Parallel",
              "-XX:+UseParallelGC",
              "maximum throughput",
              "batch jobs where pauses are acceptable",
              "tens to hundreds of ms"),
          new CollectorCatalogEntry(
              "G1",
              "-XX:+UseG1GC",
              "regionized with predictable pauses, default since Java 9",
              "most balanced services",
              "target around 200ms, often tens of ms"),
          new CollectorCatalogEntry(
              "ZGC",
              "-XX:+UseZGC",
              "ultra-low pause that stays flat as the heap grows",
              "very large heaps that need low latency",
              "sub-millisecond"),
          new CollectorCatalogEntry(
              "Shenandoah",
              "-XX:+UseShenandoahGC",
              "ultra-low pause with concurrent compaction",
              "very large heaps that need low latency",
              "sub-millisecond"));

  private volatile long allocationSink;

  public List<CollectorCatalogEntry> catalog() {
    return CATALOG;
  }

  public List<CollectorView> activeCollectors() {
    return ManagementFactory.getGarbageCollectorMXBeans().stream()
        .map(
            bean ->
                new CollectorView(
                    bean.getName(),
                    classifyCollector(bean),
                    List.of(bean.getMemoryPoolNames()),
                    bean.getCollectionCount(),
                    bean.getCollectionTime()))
        .sorted(Comparator.comparing(CollectorView::name))
        .toList();
  }

  public GenerationSnapshot generations() {
    List<GenerationView> young = new ArrayList<>();
    List<GenerationView> old = new ArrayList<>();
    List<GenerationView> other = new ArrayList<>();
    for (MemoryPoolMXBean pool : ManagementFactory.getMemoryPoolMXBeans()) {
      GenerationView view = toView(pool);
      switch (view.generation()) {
        case "young" -> young.add(view);
        case "old" -> old.add(view);
        default -> other.add(view);
      }
    }
    return new GenerationSnapshot(
        Instant.now(),
        young,
        old,
        other,
        "objects are born in a young-gen pool, age across survivor spaces on each minor GC, "
            + "and are promoted to the old gen once they survive the tenuring threshold");
  }

  public AllocationResult allocateShortLived(int arrays, int kilobytes) {
    if (arrays < 1 || arrays > MAX_ARRAYS) {
      throw new InvalidAllocationRequestException("arrays must be between 1 and " + MAX_ARRAYS);
    }
    if (kilobytes < 1 || kilobytes > MAX_KILOBYTES) {
      throw new InvalidAllocationRequestException(
          "kilobytes must be between 1 and " + MAX_KILOBYTES);
    }
    long bytesEach = Math.multiplyExact((long) kilobytes, BYTES_PER_KILOBYTE);
    long totalBytes = Math.multiplyExact(bytesEach, arrays);
    if (totalBytes > MAX_TOTAL_BYTES) {
      throw new InvalidAllocationRequestException(
          "total churn must stay within " + MAX_TOTAL_BYTES + " bytes");
    }
    long youngBefore = youngCollectionCount();
    long checksum = 0;
    for (int i = 0; i < arrays; i++) {
      byte[] shortLived = new byte[(int) bytesEach];
      shortLived[0] = (byte) i;
      shortLived[shortLived.length - 1] = (byte) i;
      checksum += shortLived[0] + shortLived[shortLived.length - 1];
    }
    allocationSink = checksum;
    long youngAfter = youngCollectionCount();
    return new AllocationResult(
        arrays,
        kilobytes,
        totalBytes,
        youngBefore,
        youngAfter,
        youngAfter - youngBefore,
        "each array is discarded immediately, so it dies in Eden; lock-free TLAB bump "
            + "allocation fills Eden until a minor GC copies the few survivors and reclaims the "
            + "rest, so the young collection count rises while retained memory stays near zero");
  }

  private long youngCollectionCount() {
    return ManagementFactory.getGarbageCollectorMXBeans().stream()
        .filter(bean -> "young".equals(classifyCollector(bean)))
        .mapToLong(GarbageCollectorMXBean::getCollectionCount)
        .sum();
  }

  private String classifyCollector(GarbageCollectorMXBean bean) {
    String name = bean.getName();
    if (name.contains("Young")
        || name.contains("Scavenge")
        || name.contains("ParNew")
        || name.contains("Minor")
        || name.equals("Copy")) {
      return "young";
    }
    return "old-or-full";
  }

  private GenerationView toView(MemoryPoolMXBean pool) {
    MemoryUsage usage = pool.getUsage();
    return new GenerationView(
        classifyPool(pool.getName()),
        pool.getName(),
        pool.getType().name(),
        usage == null ? 0 : usage.getUsed(),
        usage == null ? 0 : usage.getCommitted(),
        usage == null ? -1 : usage.getMax());
  }

  private String classifyPool(String name) {
    if (name.contains("Eden") || name.contains("Survivor")) {
      return "young";
    }
    if (name.contains("Old") || name.contains("Tenured")) {
      return "old";
    }
    return "non-heap";
  }
}
