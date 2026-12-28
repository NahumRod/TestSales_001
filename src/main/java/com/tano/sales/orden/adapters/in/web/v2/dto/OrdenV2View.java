package com.tano.sales.orden.adapters.in.web.v2.dto;

import com.tano.sales.datos.orden.projection.OrdenProjection;
import com.tano.sales.orden.application.dto.OrdenResponseDto;
import java.math.BigDecimal;
import java.time.LocalDate;

public record OrdenV2View(Order order) {

  public record Order(
      Long id,
      Long customerId,
      LocalDate orderDate,
      String status,
      BigDecimal total,
      String paymentMethod,
      String notes,
      String createdBy) {}

  public static OrdenV2View from(OrdenResponseDto dto) {
    return new OrdenV2View(
        new Order(
            dto.ordenId(),
            dto.clienteId(),
            dto.fechaOrden(),
            dto.estado(),
            dto.totalOrden(),
            dto.metodoPago(),
            dto.notas(),
            dto.usuarioCreacion()));
  }

  public static OrdenV2View from(OrdenProjection projection) {
    return new OrdenV2View(
        new Order(
            projection.getOrdenId(),
            projection.getClienteId(),
            projection.getFechaOrden(),
            projection.getEstado(),
            projection.getTotalOrden(),
            projection.getMetodoPago(),
            projection.getNotas(),
            projection.getUsuarioCreacion()));
  }
}
