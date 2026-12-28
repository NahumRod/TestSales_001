package com.tano.sales.detalleorden.adapters.in.web.v2.dto;

import com.tano.sales.datos.detalleorden.projection.DetalleOrdenProjection;
import com.tano.sales.detalleorden.application.dto.DetalleOrdenResponseDto;
import java.math.BigDecimal;

public record DetalleOrdenV2View(OrderDetail orderDetail) {

  public record OrderDetail(
      Long id,
      Long orderId,
      Long productId,
      Integer quantity,
      BigDecimal unitPrice,
      BigDecimal subtotal,
      String createdBy) {}

  public static DetalleOrdenV2View from(DetalleOrdenResponseDto dto) {
    return new DetalleOrdenV2View(
        new OrderDetail(
            dto.detalleId(),
            dto.ordenId(),
            dto.productoId(),
            dto.cantidad(),
            dto.precioUnitario(),
            dto.subtotal(),
            dto.usuarioCreacion()));
  }

  public static DetalleOrdenV2View from(DetalleOrdenProjection projection) {
    return new DetalleOrdenV2View(
        new OrderDetail(
            projection.getDetalleId(),
            projection.getOrdenId(),
            projection.getProductoId(),
            projection.getCantidad(),
            projection.getPrecioUnitario(),
            projection.getSubtotal(),
            projection.getUsuarioCreacion()));
  }
}
