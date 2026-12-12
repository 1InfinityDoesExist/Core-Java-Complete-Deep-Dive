# Generational Heap and Collectors

This application makes the generational heap observable through the JVM management beans.

- `GET /api/gc/collectors` reports the garbage collectors that are actually active, the pools
  each one manages, and its collection count and accumulated pause time.
- `GET /api/gc/collectors/catalog` lists Serial, Parallel, G1, ZGC, and Shenandoah with the flag
  that selects each one and the pause behavior to expect.
- `GET /api/gc/generations` splits the heap pools into young (Eden and survivor spaces) and old,
  showing used, committed, and maximum bytes.
- `POST /api/gc/allocate?arrays=20000&kilobytes=4` allocates a burst of immediately discarded
  arrays so they die in Eden, then reports how many minor collections that churn triggered.

Run:

```bash
mvn spring-boot:run
```

Pick a different collector to see the collector list and pause behavior change:

```bash
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-XX:+UseParallelGC -Xlog:gc"
```

The allocation burst is capped at 200000 arrays and 512 MiB of total churn, and every array is
discarded immediately, so retained memory stays near zero and the server cannot be exhausted.
