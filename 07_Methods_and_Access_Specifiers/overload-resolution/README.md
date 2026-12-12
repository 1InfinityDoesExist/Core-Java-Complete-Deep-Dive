# Overload Resolution

Shows the three phases the compiler uses to pick an overload, resolved entirely at
compile time.

- `exactBeatsEverything`: with all candidates present, `pick(1)` binds to `pick(int)`.
- `wideningBeatsBoxing`: without `int`, `pick(1)` widens to `pick(long)` rather than
  boxing to `pick(Integer)`.
- `boxingBeatsVarargs`: without a primitive candidate, `pick(1)` boxes to `pick(Integer)`
  rather than using the varargs form.
- `fixedArityBeatsVarargs`: `pick(1, 2)` binds to the fixed `pick(int, int)` over
  `pick(int...)`.

`GET /overload-resolution` returns the chosen overload for each scenario.

Run:

```bash
mvn spring-boot:run
```
