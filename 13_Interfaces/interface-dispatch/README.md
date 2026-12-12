# Interface Dispatch

`DispatchSample` has three methods that all call `size()` on the same underlying `ArrayList`, but
through different reference types. The service reads the compiled bytecode with the ASM library
that ships inside `spring-core` and counts the actual `invokeinterface` and `invokevirtual`
instructions per method. A `List`-typed call compiles to `invokeinterface`, an `ArrayList`-typed
call compiles to `invokevirtual`, and `mixed` shows one of each on the same object. The endpoint
also runs the methods to confirm the runtime result is identical regardless of the opcode.

Run `mvn spring-boot:run`, then `./curl.sh`.
