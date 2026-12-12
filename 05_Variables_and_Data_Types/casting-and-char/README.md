# Casting and Char

Demonstrates conversions between primitive types.

- Widening (`int` to `long`/`double`) is implicit and lossless.
- Narrowing (`double` to `int`) needs an explicit cast and truncates toward zero.
- Narrowing an out-of-range `long` to `int` discards the high bits.
- `char` is the only unsigned integer type, so `(char) (byte) -1` becomes `65535`.
- Integer division truncates: `5 / 2` is `2` while `5.0 / 2` is `2.5`.

`GET /casting` returns all scenarios.

Run:

```bash
mvn spring-boot:run
```
