# Reflection Cost

The same trivial method `Calculator.increment(int)` is called millions of times three ways: a
direct call, a cached `Method.invoke`, and a bound `MethodHandle.invokeExact`. Each path is warmed
up to let the JIT compile it, then timed. The endpoint returns nanoseconds per call and the
slowdown relative to the direct call so the reflection tax is visible as numbers.

Absolute nanoseconds vary by machine and warm-up, so treat the relative ordering as the lesson:
direct is fastest, `Method.invoke` is the slowest (it boxes arguments and runs access checks on
every call), and a bound `MethodHandle` sits in between.

Run `mvn spring-boot:run`, then `./curl.sh`.
