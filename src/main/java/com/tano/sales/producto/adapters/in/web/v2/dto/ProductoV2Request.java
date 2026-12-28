package com.tano.sales.producto.adapters.in.web.v2.dto;

import java.math.BigDecimal;

public record ProductoV2Request(
    String name,
    String description,
    BigDecimal unitPrice,
    String category,
    Integer stock,
    String status,
    String createdBy) {}
