package com.tano.sales.producto.application.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.Date;

public record ProductoResponseDto(
    @NotNull Long productoId,
    @NotNull @Size(max = 150) String nombre,
    String descripcion,
    @NotNull @Positive BigDecimal precioUnitario,
    @Size(max = 50) String categoria,
    @NotNull @Positive Integer stock,
    @Size(min = 1, max = 1) String estado,
    Date fechaAlta,
    @NotNull @Size(max = 50) String usuarioCreacion) {}
