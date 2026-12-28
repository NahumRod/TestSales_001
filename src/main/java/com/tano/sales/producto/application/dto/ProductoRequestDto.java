package com.tano.sales.producto.application.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record ProductoRequestDto(
    @NotNull @Size(max = 150) String nombre,
    String descripcion,
    @NotNull @DecimalMin(value = "0.01", inclusive = true) BigDecimal precioUnitario,
    @Size(max = 50) String categoria,
    @Min(0) Integer stock,
    @Size(min = 1, max = 1) @NotNull String estado,
    @NotNull @Size(max = 50) String usuarioCreacion) {}
