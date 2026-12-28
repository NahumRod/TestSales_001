package com.tano.sales.detalleorden.adapters.in.web.v2.dto;

import java.math.BigDecimal;

public record DetalleOrdenV2Request(
    Long orderId, Long productId, Integer quantity, BigDecimal unitPrice, String createdBy) {}
