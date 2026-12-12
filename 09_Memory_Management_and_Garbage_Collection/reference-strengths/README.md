# Reference Strengths

The quartet demo (`GET /api/references/demo`) creates strong, soft, weak, and phantom references and reports their observable contracts. Explicit `clear()` and `enqueue()` calls make that result deterministic; it never calls `System.gc()`.

The WeakHashMap demo (`GET /api/references/weak-hash-map`) fills a `WeakHashMap` and a `HashMap` with equivalent entries, drops the strong references to the weak map's keys, and reports each map's size. Because this endpoint has to observe automatic key eviction, it requests a best-effort `System.gc()` in a short bounded loop; the weak map shrinks while the strong map stays full.

Run:

```bash
mvn spring-boot:run
```

Use `curl.sh` for the quartet demo, the WeakHashMap demo, each supported reference type, and an unsupported type that returns HTTP 400.
