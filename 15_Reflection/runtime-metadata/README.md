# Runtime Metadata

Three things reflection can (and cannot) recover after compilation, shown on one `CatalogEntry`:

- **generics** — erasure strips type arguments from objects, but the field and method *signatures*
  survive, so `getGenericType` / `getGenericReturnType` rebuild `Map<String, List<Integer>>` and
  `List<String>`;
- **annotation retention** — the `RUNTIME` `@RuntimeTag` is readable via `getAnnotation`, while the
  `CLASS`-retained `@ClassTag` is invisible at run time (and a `SOURCE` annotation never reaches
  bytecode);
- **accessibility and the module wall** — `trySetAccessible` grants access to the class's own
  private field but returns `false` (instead of throwing) for `java.lang.Integer#value`, because
  `java.base` does not open `java.lang` to the unnamed module.

Run `mvn spring-boot:run`, then `./curl.sh`.
