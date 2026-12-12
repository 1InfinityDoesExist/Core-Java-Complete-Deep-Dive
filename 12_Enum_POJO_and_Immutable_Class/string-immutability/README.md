# Why String Is Immutable

`String` is `final` and holds a private final backing array, so its characters never change once
created. This module makes the consequences observable.

- `GET /api/strings/pool` shows that equal literals share one pooled instance, a string built at
  runtime is a distinct object, and `intern()` returns the pooled copy.
- `GET /api/strings/immutability` shows that a transforming method returns a new `String` while the
  original is unchanged, that `String` is a `final` class, and that its `hashCode` is stable. It
  lists the four benefits immutability enables: pooling, cached hashing, thread-safety, security.

Run:

```bash
mvn spring-boot:run
```

Use `curl.sh` to call both read-only endpoints.
