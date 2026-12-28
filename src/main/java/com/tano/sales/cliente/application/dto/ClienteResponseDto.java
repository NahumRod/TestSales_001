package com.tano.sales.cliente.application.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ClienteResponseDto(
    @NotNull Long clienteId,
    @NotNull @Size(max = 100) String nombre,
    @NotNull @Size(max = 100) String apellido,
    @Size(min = 1, max = 1) String genero,
    @NotNull LocalDate fechaNacimiento,
    @NotNull @Size(max = 255) String email,
    @Size(max = 20) String telefono,
    @Size(max = 255) String direccion,
    @Size(max = 100) String ciudad,
    @Size(max = 10) String codigoPostal,
    @Size(max = 50) String pais,
    @Size(max = 20) String estadoCivil,
    @PositiveOrZero BigDecimal ingresosAnuales,
    LocalDate fechaRegistro,
    @Size(min = 1, max = 1) String activo,
    @Size(max = 20) String tipoCliente,
    String comentarios,
    @PositiveOrZero Integer puntosFidelidad,
    @Size(max = 10) String nivelRiesgo,
    @NotNull @Size(max = 50) String usuarioCreacion) {}
