# Bounded Generic Methods

The service uses `<T> T firstOrNull` to preserve the element type and `<T extends Comparable<T>> T max` to unlock type-safe comparison. Empty input demonstrates the nullable generic result; null elements are rejected.

`GET /api/generic-methods/self-type` shows the recursive self-type bound `FluentBuilder<T extends FluentBuilder<T>>`: the inherited `step(...)` returns the concrete `DeploymentBuilder`, so a chain keeps flowing into subclass-only methods.

Run:

```bash
mvn spring-boot:run
```

Use `./curl.sh`.
