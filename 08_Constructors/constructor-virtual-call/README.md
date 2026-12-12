# Constructor Virtual Call

Demonstrates the biggest constructor gotcha: calling an overridable method from a
constructor.

`Base` calls the overridable `describe()` from its constructor. When a `Sub` is created,
`super()` runs first and dispatches to `Sub.describe()`, but `Sub`'s field initializer
has not run yet, so the method reads `name` as its default `null`. After construction the
field holds `Rex`.

`GET /constructor-virtual-call` returns the value seen during construction (null) versus
after construction (Rex).

Run:

```bash
mvn spring-boot:run
```
