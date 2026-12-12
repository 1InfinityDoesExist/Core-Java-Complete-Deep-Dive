package com.codivora.education.demeter.domain;

public final class Order {
  private final Customer customer;

  public Order(Customer customer) {
    this.customer = customer;
  }

  public Customer getCustomer() {
    return customer;
  }

  public String shippingCityUpper() {
    return customer.shippingCityUpper();
  }
}
