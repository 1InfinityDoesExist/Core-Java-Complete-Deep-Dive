package com.codivora.education.abstraction.domain;

public interface Traceable {
  default String trace(String action) {
    return getClass().getSimpleName() + " -> " + action;
  }
}
