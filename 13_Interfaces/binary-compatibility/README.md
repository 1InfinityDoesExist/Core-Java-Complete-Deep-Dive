# Binary Compatibility

`PricingRule` gained the `default` method `describe()` after `LegacyFlatDiscount` was already
written. The legacy rule still compiles unchanged and inherits a working body, while
`TieredDiscount` overrides it. The endpoint applies both rules, reports whether each got
`describe()` by inheritance, and reflectively classifies every interface method as abstract,
default, or static. This is why Java 8 could add `forEach`/`stream` to `Iterable`/`Collection`
without breaking the thousands of existing implementers.

Adding an abstract method instead would break old implementers with `AbstractMethodError`; that
negative case needs an old class file compiled against the previous interface and run against the
new one, so it cannot be reproduced deterministically inside a single Maven module.

Run `mvn spring-boot:run`, then `./curl.sh`.
