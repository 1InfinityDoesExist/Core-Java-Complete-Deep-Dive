# Memory Leak Patterns

Garbage collection only removes unreachable objects. This application safely demonstrates the three classic leaks, each a different disguise of unintentional reachability:

- a payload retained by a static repository;
- a subscriber retained by an event publisher;
- a value bound to a pooled thread through a `ThreadLocal` and never removed.

Matching delete operations show the fix (every `add`/`set` needs a matching `remove`). Payloads and thread-local values are limited to 256 KiB so the example cannot casually exhaust the server.

Run:

```bash
mvn spring-boot:run
```

Use `curl.sh` to retain, inspect, release, and validate an oversized failure.
