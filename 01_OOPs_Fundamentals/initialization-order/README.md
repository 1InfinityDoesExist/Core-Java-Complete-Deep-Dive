# Initialization Order

This application shows the order in which a class comes to life: static field, static block (once at class load), then on every `new` the instance field, instance block, and constructor body. It also shows constructor chaining, where `this(...)` delegates to another constructor that runs before the delegating constructor's own body.

Run:

```bash
mvn spring-boot:run
```

`curl.sh` calls the endpoint that returns the recorded initialization sequence and the constructor-chaining trace.
