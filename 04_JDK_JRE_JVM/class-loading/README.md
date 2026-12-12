# Class Loading

Demonstrates the class-loading lifecycle and the parent-delegation model.

- `/class-loading/load` uses `Class.forName` with `initialize=false`, producing the
  `Class` object without running static initialization.
- `/class-loading/initialize` triggers initialization through active static use.
  Repeated calls show initialization happens exactly once.
- `/class-loading/delegation-chain` walks `getParent()` from the application loader up
  to the bootstrap loader (shown as `null`).
- `/class-loading/spoofing-prevention` shows the real `java.lang.String` is owned by the
  bootstrap loader and that defining a fake `java.*` class is refused with a
  `SecurityException`.

Run:

```bash
mvn spring-boot:run
```
