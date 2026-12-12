# Reference Strengths

Demonstrates the four reference strengths and the tools built on the soft/weak/phantom
family.

- `strengthLadder` summarizes strong, soft, weak, and phantom references.
- `weakHashMapEviction` stores two keys, drops the strong reference to one, and shows the
  entry auto-evicting after garbage collection while the retained key stays.
- `softReference` shows a soft reference stays live while memory is available.
- `cleaner` registers a cleanup action with `java.lang.ref.Cleaner` and shows it running
  after the object becomes unreachable, the modern replacement for `finalize`.

Garbage collection is requested with `System.gc()`; the demo waits briefly for it.

`GET /reference-strengths` returns all scenarios.

Run:

```bash
mvn spring-boot:run
```
