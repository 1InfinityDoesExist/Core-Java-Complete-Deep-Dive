package com.codivora.education.loading.service;

import com.codivora.education.loading.domain.InitializationProbe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ClassLoadingService {
  private static final String PROBE_CLASS =
      "com.codivora.education.loading.domain.InitializationProbe";

  public Map<String, Object> loadWithoutInitialization() throws ClassNotFoundException {
    ClassLoader loader = getClass().getClassLoader();
    Class<?> loaded = Class.forName(PROBE_CLASS, false, loader);
    return Map.of(
        "className", loaded.getName(),
        "loader", loaded.getClassLoader().getName(),
        "initializedByThisOperation", false);
  }

  public Map<String, Object> initializeOnActiveUse() {
    int value = InitializationProbe.value();
    return Map.of(
        "value",
        value,
        "initializationCount",
        InitializationProbe.initializationCount(),
        "initializedByActiveUse",
        true);
  }

  public List<Map<String, String>> delegationChain() {
    List<Map<String, String>> chain = new ArrayList<>();
    for (ClassLoader loader = getClass().getClassLoader();
        loader != null;
        loader = loader.getParent()) {
      Map<String, String> node = new LinkedHashMap<>();
      node.put("loader", loader.getName());
      node.put("type", loader.getClass().getName());
      node.put(
          "parent",
          loader.getParent() == null ? "bootstrap (native, null)" : loader.getParent().getName());
      chain.add(node);
    }
    Map<String, String> bootstrap = new LinkedHashMap<>();
    bootstrap.put("loader", "bootstrap");
    bootstrap.put("type", "native code (no Java ClassLoader object)");
    bootstrap.put("parent", "none");
    chain.add(bootstrap);
    return chain;
  }

  public Map<String, Object> spoofingPrevention() {
    ClassLoader realStringLoader = String.class.getClassLoader();
    String attemptResult;
    try {
      new NamingLoader().defineProhibited("java.lang.String", new byte[] {1, 2, 3, 4});
      attemptResult = "unexpected success";
    } catch (SecurityException rejected) {
      attemptResult = rejected.getClass().getSimpleName() + ": " + rejected.getMessage();
    }
    return Map.of(
        "realStringLoadedBy",
        realStringLoader == null ? "bootstrap (null)" : realStringLoader.getName(),
        "attemptToDefineFakeJavaLangString",
        attemptResult,
        "explanation",
        "parent delegation returns the bootstrap String and defining any java.* class is refused");
  }

  private static final class NamingLoader extends ClassLoader {
    Class<?> defineProhibited(String name, byte[] bytes) {
      return defineClass(name, bytes, 0, bytes.length);
    }
  }
}
