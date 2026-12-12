package com.codivora.education.metadata.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RuntimeTag("catalog")
@ClassTag("build-only")
public final class CatalogEntry {
  private final String secret = "hidden";
  private final Map<String, List<Integer>> index = new HashMap<>();

  public List<String> roles() {
    return List.of("reader", "writer");
  }

  public Map<String, List<Integer>> index() {
    return index;
  }

  public String secret() {
    return secret;
  }
}
