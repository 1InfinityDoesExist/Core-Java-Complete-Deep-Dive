package com.codivora.education.varkinds.domain;

import java.util.LinkedHashMap;
import java.util.Map;

public final class DefaultsHolder {
  private byte byteField;
  private short shortField;
  private int intField;
  private long longField;
  private float floatField;
  private double doubleField;
  private char charField;
  private boolean booleanField;
  private String referenceField;

  public Map<String, Object> uninitializedDefaults() {
    Map<String, Object> defaults = new LinkedHashMap<>();
    defaults.put("byte", byteField);
    defaults.put("short", shortField);
    defaults.put("int", intField);
    defaults.put("long", longField);
    defaults.put("float", floatField);
    defaults.put("double", doubleField);
    defaults.put("charCodePoint", (int) charField);
    defaults.put("boolean", booleanField);
    defaults.put("reference", referenceField);
    return defaults;
  }
}
