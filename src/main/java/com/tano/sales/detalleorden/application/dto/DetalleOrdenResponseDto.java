package com.tano.sales.detalleorden.application.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record DetalleOrdenResponseDto(
    @NotNull Long detalleId,
    @NotNull Long ordenId,
    @NotNull Long productoId,
    @NotNull @Positive Integer cantidad,
    @NotNull @Positive BigDecimal precioUnitario,
    @NotNull BigDecimal subtotal,
    @NotNull @Size(max = 50) String usuarioCreacion) {}
