# Escape Analysis

Shows that not every `new` reaches the heap. Two hot loops allocate the same `Point`
objects. In the non-escaping loop the object never leaves the method, so after C2
compiles the loop it applies scalar replacement and allocates almost nothing. In the
escaping loop each object is stored in a shared field, so it must live on the heap.

`/escape/compare?iterations=1000000` warms up both loops, then measures per-thread
allocated bytes for each and reports the difference. The non-escaping loop reports zero
bytes; the escaping loop reports one object per iteration.

Scalar replacement is a C2 optimization, so this module disables the plugin's
`optimizedLaunch` (which otherwise pins the JVM to C1 with `-XX:TieredStopAtLevel=1`).

Run:

```bash
mvn spring-boot:run
```
