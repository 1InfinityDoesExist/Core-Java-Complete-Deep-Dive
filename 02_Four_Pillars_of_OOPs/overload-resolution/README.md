# Overload Resolution

This application shows how the compiler chooses between overloaded methods. For the same argument the compiler prefers an exact or widening match over autoboxing, and autoboxing over varargs. `prefer(1)` selects the `long` overload (widening); when no widening candidate exists, `withoutWidening(1)` falls back to the boxed `Integer` overload before varargs.

Run:

```bash
mvn spring-boot:run
```

`curl.sh` calls the endpoint that reports which overload each call resolved to.
