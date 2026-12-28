package com.tano.sales.cliente.adapters.in.web.v2.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ClienteV2Request(
    String firstName,
    String lastName,
    String gender,
    LocalDate dateOfBirth,
    String email,
    String phone,
    Address address,
    String maritalStatus,
    BigDecimal annualIncome,
    String active,
    String customerType,
    String comments,
    Integer loyaltyPoints,
    String riskLevel,
    String createdBy) {

  public record Address(String street, String city, String postalCode, String country) {}
}
