package com.tano.sales.producto.adapters.in.web.v2.dto;

import com.tano.sales.datos.producto.projection.ProductoProjection;
import com.tano.sales.producto.application.dto.ProductoResponseDto;
import java.math.BigDecimal;
import java.util.Date;

public record ProductoV2View(Product product) {

  public record Product(
      Long id,
      String name,
      String description,
      BigDecimal unitPrice,
      String category,
      Integer stock,
      String status,
      Date createdAt,
      String createdBy) {}

  public static ProductoV2View from(ProductoResponseDto dto) {
    return new ProductoV2View(
        new Product(
            dto.productoId(),
            dto.nombre(),
            dto.descripcion(),
            dto.precioUnitario(),
            dto.categoria(),
            dto.stock(),
            dto.estado(),
            dto.fechaAlta(),
            dto.usuarioCreacion()));
  }

  public static ProductoV2View from(ProductoProjection projection) {
    return new ProductoV2View(
        new Product(
            projection.getProductoId(),
            projection.getNombre(),
            projection.getDescripcion(),
            projection.getPrecioUnitario(),
            projection.getCategoria(),
            projection.getStock(),
            projection.getEstado(),
            projection.getFechaAlta(),
            projection.getUsuarioCreacion()));
  }
}
