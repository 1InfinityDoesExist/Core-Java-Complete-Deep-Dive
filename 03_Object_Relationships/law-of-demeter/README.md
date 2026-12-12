# Law of Demeter

This application shows the Law of Demeter (the principle of least knowledge). The "train wreck" reaches through `order.getCustomer().getAddress().getCity()` to talk to friends-of-friends, so any change to those shapes breaks the caller. The "tell, don't ask" version calls `order.shippingCityUpper()` and lets each object delegate to its own immediate friend.

Run:

```bash
mvn spring-boot:run
```

`curl.sh` calls the endpoint that returns both expressions and their results.
