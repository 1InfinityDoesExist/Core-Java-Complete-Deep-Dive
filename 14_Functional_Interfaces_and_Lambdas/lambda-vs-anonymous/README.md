# Lambda vs Anonymous Class

Three `Supplier<String>` instances with identical behavior are built three ways: a non-capturing
lambda, an anonymous class, and a capturing lambda. The endpoint reports the observable
differences that prove a lambda is not just sugar for an anonymous class:

- the anonymous class is `isAnonymousClass()` and has a real `$1.class` file on the classpath;
- the lambda is a hidden, synthetic class produced at run time by `invokedynamic` /
  `LambdaMetafactory`, with no class file on disk;
- the non-capturing lambda is reused as a singleton (`==` is true across calls) while the
  anonymous class and the capturing lambda allocate a fresh instance every call.

The singleton reuse for a non-capturing lambda is an OpenJDK/HotSpot observation, not a language
guarantee, so it must never drive program logic.

Run `mvn spring-boot:run`, then `./curl.sh`.
