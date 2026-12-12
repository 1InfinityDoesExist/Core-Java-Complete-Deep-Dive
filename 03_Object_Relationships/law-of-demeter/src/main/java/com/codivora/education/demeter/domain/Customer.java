package com.codivora.education.demeter.domain;

public final class Customer {
  private final Address address;

  public Customer(Address address) {
    this.address = address;
  }

  public Address getAddress() {
    return address;
  }

  public String shippingCityUpper() {
    return address.cityUpper();
  }
}
