# Memory Management and Garbage Collection

These independent Spring Boot applications turn the code-relevant examples from the PDF into safe, observable APIs.

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `memory-inspector` | 8901 | Heap, non-heap, pool, buffer, class, and thread metrics |
| `reference-strengths` | 8902 | Strong, soft, weak, and phantom references plus `WeakHashMap` |
| `resource-cleanup` | 8903 | `AutoCloseable`, try-with-resources, and `Cleaner` |
| `memory-leaks` | 8904 | Static-root, listener, and `ThreadLocal` retention plus cleanup |
| `gc-log-parser` | 8905 | Parsing and interpreting a unified GC log line |
| `gc-generations` | 8906 | Generational pools, active collectors, and minor-GC churn |

Build every project:

```bash
mvn clean verify
```

Run one project:

```bash
cd memory-inspector
mvn spring-boot:run
```

Each project contains its own README and executable `curl.sh`. The examples do not force garbage collection or deliberately exhaust memory because collection timing is nondeterministic and an intentional OOM would make the exercises unsafe.
