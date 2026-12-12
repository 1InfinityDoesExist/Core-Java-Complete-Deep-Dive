# Modern String

Demonstrates the string features added in recent Java releases.

- Text blocks (`"""`) for multi-line literals with incidental indentation stripped.
- `isBlank` for empty or whitespace-only strings.
- `strip`, `stripLeading`, `stripTrailing` for Unicode-aware trimming.
- `repeat`, `lines` (a stream of lines), and the instance `formatted` method.

`GET /modern-string` returns each feature in action.

Run:

```bash
mvn spring-boot:run
```
