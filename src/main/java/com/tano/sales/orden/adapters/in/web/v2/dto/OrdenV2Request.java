package com.tano.sales.orden.adapters.in.web.v2.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record OrdenV2Request(
    Long customerId,
    LocalDate orderDate,
    String status,
    BigDecimal total,
    String paymentMethod,
    String notes,
    String createdBy) {}
