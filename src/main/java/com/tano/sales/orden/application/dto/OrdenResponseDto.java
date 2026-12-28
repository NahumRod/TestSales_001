package com.tano.sales.orden.application.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record OrdenResponseDto(
    @NotNull Long ordenId,
    @NotNull Long clienteId,
    @NotNull LocalDate fechaOrden,
    @NotNull @Size(max = 20) String estado,
    @DecimalMin(value = "0.0", inclusive = true) BigDecimal totalOrden,
    @Size(max = 30) String metodoPago,
    String notas,
    @NotNull @Size(max = 50) String usuarioCreacion) {}
