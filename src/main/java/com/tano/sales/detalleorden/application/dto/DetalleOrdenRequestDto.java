package com.tano.sales.detalleorden.application.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record DetalleOrdenRequestDto(
    @NotNull Long ordenId,
    @NotNull Long productoId,
    @NotNull @Positive Integer cantidad,
    @NotNull @DecimalMin(value = "0.00", inclusive = true) BigDecimal precioUnitario,
    @NotNull @Size(max = 50) String usuarioCreacion) {}
