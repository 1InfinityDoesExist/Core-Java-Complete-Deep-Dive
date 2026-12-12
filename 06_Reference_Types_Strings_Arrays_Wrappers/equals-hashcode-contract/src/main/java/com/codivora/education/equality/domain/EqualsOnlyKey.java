package com.codivora.education.equality.domain;

public final class EqualsOnlyKey {
  private final String city;
  private final int zone;

  public EqualsOnlyKey(String city, int zone) {
    this.city = city;
    this.zone = zone;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof EqualsOnlyKey key)) {
      return false;
    }
    return zone == key.zone && city.equals(key.city);
  }
}
