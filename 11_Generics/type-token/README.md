# Super-Type Token

`Class<T>` represents a reifiable simple type such as `String`, but not `List<String>`. An anonymous subclass of `TypeReference<List<String>>` retains that parameterized superclass signature for reflection.

- `GET /api/type-tokens` recovers `List<String>` from the anonymous super-type token.
- `GET /api/type-tokens/simple` shows the simple `Class<T>` token form: `isInstance` and `cast` filter a mixed list by runtime type, which works for `String` but cannot express `List<String>`.

Run:

```bash
mvn spring-boot:run
```

Use `./curl.sh`.
