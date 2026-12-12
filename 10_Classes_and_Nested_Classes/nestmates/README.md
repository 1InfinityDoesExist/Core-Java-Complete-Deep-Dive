# Nestmates and Modern Nested-Class Rules

This module makes the "under the hood" nested-class mechanics observable through reflection.

- `GET /api/nestmates/nest` reports the nest host and nest members of `NestFamily` and confirms
  that the inner and static-nested classes are nestmates. These come from the `NestHost` and
  `NestMembers` class-file attributes added by JEP 181 in Java 11.
- `GET /api/nestmates/private-access` shows the inner class reading the outer's `private` field
  and confirms that no synthetic `access$` bridge methods were generated, because nestmates now
  access each other's private members directly.
- `GET /api/nestmates/inner-statics` shows that a non-static inner class declares real static
  members, which has been legal since Java 16 (JEP 395); before that only static final
  compile-time constants were allowed.

Run:

```bash
mvn spring-boot:run
```

Use `curl.sh` to call all three read-only endpoints.
