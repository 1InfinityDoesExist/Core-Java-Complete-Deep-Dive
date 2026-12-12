# Abstraction Choice

`EmailChannel` extends the abstract class `AbstractChannel` (constructor-initialized state, a
`protected` helper, and a `final` template method `send`) while also implementing the `Retryable`
and `Traceable` interfaces (inherited `default` behavior and multiple inheritance of type). The
endpoint runs one delivery and returns a capability matrix that contrasts what only an abstract
class can offer against what an interface can offer.

Run `mvn spring-boot:run`, then `./curl.sh`.
