# Override Rules

Demonstrates what an override may and may not change.

- `covariantReturn`: `Dog.reproduce` returns `Dog` while the declared return type is
  `Animal`; the runtime type of the result is `Dog`.
- `instanceOverride`: through an `Animal` reference to a `Dog`, `kind()` resolves to the
  `Dog` version at runtime (dynamic dispatch).
- `staticHiding`: `category()` is static, so `Animal.category()` and `Dog.category()` are
  independent; a static call binds by declared type, it is hidden, not overridden.
- `overrideDirections` lists the legal directions: covariant return, narrower exceptions,
  wider access, and static hiding.

`GET /override-rules` returns all scenarios.

Run:

```bash
mvn spring-boot:run
```
