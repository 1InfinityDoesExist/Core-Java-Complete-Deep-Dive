package com.codivora.education.lifecycle.service;

import com.codivora.education.lifecycle.domain.ChainedBox;
import com.codivora.education.lifecycle.domain.InitializationOrderDemo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class InitializationOrderService {
  private volatile Map<String, Object> cached;

  public Map<String, Object> demonstrate() {
    Map<String, Object> snapshot = cached;
    if (snapshot == null) {
      snapshot = compute();
    }
    return snapshot;
  }

  private synchronized Map<String, Object> compute() {
    if (cached != null) {
      return cached;
    }
    new InitializationOrderDemo();
    List<String> afterFirstInstance = InitializationOrderDemo.steps();
    new InitializationOrderDemo();
    List<String> afterSecondInstance = InitializationOrderDemo.steps();
    List<String> secondInstanceOnly =
        List.copyOf(
            afterSecondInstance.subList(afterFirstInstance.size(), afterSecondInstance.size()));

    Map<String, Object> initialization = new LinkedHashMap<>();
    initialization.put("firstInstance", afterFirstInstance);
    initialization.put("secondInstance", secondInstanceOnly);
    initialization.put(
        "rule", "static members initialize once at class load; instance steps run on every new");

    ChainedBox box = new ChainedBox();
    Map<String, Object> chaining = new LinkedHashMap<>();
    chaining.put("constructorTrace", box.trace());
    chaining.put("width", box.width());
    chaining.put("height", box.height());
    chaining.put(
        "rule", "this(...) delegates to another constructor, which runs before the caller's body");

    Map<String, Object> result = new LinkedHashMap<>();
    result.put("initializationOrder", initialization);
    result.put("constructorChaining", chaining);
    cached = result;
    return result;
  }
}
