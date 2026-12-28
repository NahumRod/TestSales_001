package com.tano.sales.orden.application.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record OrdenRequestDto(
    @NotNull(message = "clienteId must not be null") Long clienteId,
    @NotNull(message = "fechaOrden must not be null") LocalDate fechaOrden,
    @NotBlank(message = "estado must not be blank")
        @Size(max = 20, message = "estado must be at most 20 characters")
        @Pattern(
            regexp = "Pendiente|En Proceso|Enviado|Entregado|Cancelado",
            message = "estado must be one of Pendiente, En Proceso, Enviado, Entregado, Cancelado")
        String estado,
    @NotNull(message = "totalOrden must not be null")
        @DecimalMin(
            value = "0.0",
            inclusive = true,
            message = "totalOrden must be zero or positive")
        BigDecimal totalOrden,
    @Size(max = 30, message = "metodoPago must be at most 30 characters")
        @Pattern(
            regexp = "Tarjeta|Transferencia|Efectivo|Crédito",
            message = "metodoPago must be one of Tarjeta, Transferencia, Efectivo, Crédito")
        String metodoPago,
    String notas,
    @NotBlank(message = "usuarioCreacion must not be blank")
        @Size(max = 50, message = "usuarioCreacion must be at most 50 characters")
        String usuarioCreacion) {}
