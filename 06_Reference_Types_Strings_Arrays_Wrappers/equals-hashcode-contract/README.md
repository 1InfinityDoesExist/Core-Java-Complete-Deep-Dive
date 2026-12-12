# Equals / HashCode Contract

Shows why `equals` and `hashCode` must be overridden together.

- `EqualsOnlyKey` overrides `equals` but not `hashCode`, so two equal keys get different
  identity hash codes and land in different buckets. The `HashMap` lookup returns `null`
  even though an equal key was stored.
- `CityKey` is a record, so `equals` and `hashCode` are generated consistently and the
  lookup succeeds.

`GET /equality` returns both scenarios plus the contract rules.

Run:

```bash
mvn spring-boot:run
```
