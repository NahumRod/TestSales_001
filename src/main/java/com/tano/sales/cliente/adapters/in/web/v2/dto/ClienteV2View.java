package com.tano.sales.cliente.adapters.in.web.v2.dto;

import com.tano.sales.cliente.application.dto.ClienteResponseDto;
import com.tano.sales.datos.cliente.projection.ClienteProjection;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ClienteV2View(Customer customer) {

  public record Customer(
      Long id,
      String firstName,
      String lastName,
      String gender,
      LocalDate dateOfBirth,
      String email,
      String phone,
      Address address,
      String maritalStatus,
      BigDecimal annualIncome,
      LocalDate registrationDate,
      String active,
      String customerType,
      String comments,
      Integer loyaltyPoints,
      String riskLevel,
      String createdBy) {}

  public record Address(String street, String city, String postalCode, String country) {}

  public static ClienteV2View from(ClienteResponseDto dto) {
    return new ClienteV2View(
        new Customer(
            dto.clienteId(),
            dto.nombre(),
            dto.apellido(),
            dto.genero(),
            dto.fechaNacimiento(),
            dto.email(),
            dto.telefono(),
            new Address(dto.direccion(), dto.ciudad(), dto.codigoPostal(), dto.pais()),
            dto.estadoCivil(),
            dto.ingresosAnuales(),
            dto.fechaRegistro(),
            dto.activo(),
            dto.tipoCliente(),
            dto.comentarios(),
            dto.puntosFidelidad(),
            dto.nivelRiesgo(),
            dto.usuarioCreacion()));
  }

  public static ClienteV2View from(ClienteProjection projection) {
    return new ClienteV2View(
        new Customer(
            projection.getClienteId(),
            projection.getNombre(),
            projection.getApellido(),
            projection.getGenero(),
            projection.getFechaNacimiento(),
            projection.getEmail(),
            projection.getTelefono(),
            new Address(
                projection.getDireccion(),
                projection.getCiudad(),
                projection.getCodigoPostal(),
                projection.getPais()),
            projection.getEstadoCivil(),
            projection.getIngresosAnuales(),
            projection.getFechaRegistro(),
            projection.getActivo(),
            projection.getTipoCliente(),
            null,
            projection.getPuntosFidelidad(),
            projection.getNivelRiesgo(),
            projection.getUsuarioCreacion()));
  }
}
