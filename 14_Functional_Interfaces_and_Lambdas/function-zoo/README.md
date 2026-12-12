# Function Zoo

The pipeline filters with composed predicates, transforms with composed functions, observes with a consumer, lazily supplies a summary, and uses a primitive specialization to avoid boxed length values. The `zoo` section then walks the rest of `java.util.function`: `BiFunction`, `UnaryOperator`, `BinaryOperator`, `Predicate.negate`, `Function.andThen` vs `Function.compose` (ordering differs), and the primitive specializations `IntUnaryOperator`, `IntBinaryOperator`, `IntPredicate`, and `ToIntFunction`.

Run `mvn spring-boot:run`, then `./curl.sh`.
