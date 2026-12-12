package com.codivora.education.demeter.service;

import com.codivora.education.demeter.domain.Address;
import com.codivora.education.demeter.domain.Customer;
import com.codivora.education.demeter.domain.Order;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class LawOfDemeterService {
  public Map<String, Object> demonstrate() {
    Order order = new Order(new Customer(new Address("bengaluru")));
    String reachingThrough = order.getCustomer().getAddress().getCity().toUpperCase();
    String tellDontAsk = order.shippingCityUpper();

    Map<String, Object> trainWreck = new LinkedHashMap<>();
    trainWreck.put("expression", "order.getCustomer().getAddress().getCity().toUpperCase()");
    trainWreck.put("result", reachingThrough);
    trainWreck.put("problem", "reaches through Customer and Address; shape changes break callers");

    Map<String, Object> tell = new LinkedHashMap<>();
    tell.put("expression", "order.shippingCityUpper()");
    tell.put("result", tellDontAsk);
    tell.put("benefit", "each object talks only to its immediate friend and delegates the rest");

    Map<String, Object> result = new LinkedHashMap<>();
    result.put("trainWreckScenario", trainWreck);
    result.put("tellDontAskScenario", tell);
    return result;
  }
}
