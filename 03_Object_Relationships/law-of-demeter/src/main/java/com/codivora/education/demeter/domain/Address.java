package com.codivora.education.demeter.domain;

public final class Address {
  private final String city;

  public Address(String city) {
    this.city = city;
  }

  public String getCity() {
    return city;
  }

  public String cityUpper() {
    return city.toUpperCase();
  }
}
