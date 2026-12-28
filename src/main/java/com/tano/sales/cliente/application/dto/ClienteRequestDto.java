package com.tano.sales.cliente.application.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ClienteRequestDto(
    @NotNull @Size(max = 100) String nombre,
    @NotNull @Size(max = 100) String apellido,
    @Pattern(regexp = "[MF]") String genero,
    @NotNull LocalDate fechaNacimiento,
    @NotNull @Email @Size(max = 255) String email,
    @Size(max = 20) String telefono,
    @Size(max = 255) String direccion,
    @Size(max = 100) String ciudad,
    @Size(max = 10) String codigoPostal,
    @Size(max = 50) String pais,
    @Pattern(regexp = "Soltero|Casado|Divorciado|Viudo") String estadoCivil,
    @DecimalMin(value = "0", inclusive = true) BigDecimal ingresosAnuales,
    @Pattern(regexp = "[SN]") String activo,
    @Pattern(regexp = "Minorista|Mayorista|Corporativo") String tipoCliente,
    String comentarios,
    @Min(0) Integer puntosFidelidad,
    @Pattern(regexp = "Alto|Medio|Bajo") String nivelRiesgo,
    @NotNull @Size(max = 50) String usuarioCreacion) {}
