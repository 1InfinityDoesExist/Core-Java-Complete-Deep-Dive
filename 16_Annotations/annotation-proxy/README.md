# Annotation Proxy

`@Job` uses every important legal element category. Reflection returns an annotation implementation proxy whose element methods read values stored in class metadata, including defaults. The response also reads `@Job`'s own meta-annotations reflectively, proving `@Documented` is present and reporting its `@Retention` policy and `@Target` locations.

Run `mvn spring-boot:run`, then `./curl.sh`.
