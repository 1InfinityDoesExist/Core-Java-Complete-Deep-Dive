# Memory Errors

Three runtime memory areas, three distinct crashes.

- `/memory/areas` lists the stack, heap, and Metaspace with the error each throws when
  exhausted.
- `/memory/stack-overflow` drives unbounded recursion, catches the `StackOverflowError`,
  and reports how many frames were pushed. This is about stack depth, not object size.
- `/memory/heap` requests a single oversized array that exceeds the max heap and catches
  the resulting `OutOfMemoryError: Java heap space`. The request fails fast without
  filling memory.
- `/memory/metaspace?classes=2000` defines the same probe class under many independent
  class loaders and reports Metaspace pool growth, showing why unbounded class loading
  leads to `OutOfMemoryError: Metaspace`.

Run:

```bash
mvn spring-boot:run
```
