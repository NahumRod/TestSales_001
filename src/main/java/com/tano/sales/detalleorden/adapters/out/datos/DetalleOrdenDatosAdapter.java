package com.tano.sales.detalleorden.adapters.out.datos;

import com.tano.sales.datos.detalleorden.entity.DetalleOrden;
import com.tano.sales.datos.detalleorden.projection.DetalleOrdenProjection;
import com.tano.sales.datos.detalleorden.sdk.DetalleOrdenDatosSdk;
import com.tano.sales.datos.orden.entity.Orden;
import com.tano.sales.datos.orden.sdk.OrdenDatosSdk;
import com.tano.sales.datos.producto.entity.Producto;
import com.tano.sales.datos.producto.sdk.ProductoDatosSdk;
import com.tano.sales.detalleorden.application.dto.DetalleOrdenRequestDto;
import com.tano.sales.detalleorden.application.dto.DetalleOrdenResponseDto;
import com.tano.sales.detalleorden.application.ports.out.DetalleOrdenDatosPort;
import com.tano.sales.detalleorden.domain.exceptions.DetalleOrdenNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DetalleOrdenDatosAdapter implements DetalleOrdenDatosPort {

  private final DetalleOrdenDatosSdk sdk;
  private final OrdenDatosSdk ordenSdk;
  private final ProductoDatosSdk productoSdk;

  public DetalleOrdenDatosAdapter(
      DetalleOrdenDatosSdk sdk, OrdenDatosSdk ordenSdk, ProductoDatosSdk productoSdk) {
    this.sdk = sdk;
    this.ordenSdk = ordenSdk;
    this.productoSdk = productoSdk;
  }

  @Override
  @Transactional
  public DetalleOrdenResponseDto save(DetalleOrdenRequestDto dto) {
    if (dto == null) {
      throw new IllegalArgumentException("DetalleOrdenRequestDto cannot be null");
    }
    DetalleOrden entity = toEntity(dto);
    entity.setOrden(resolveOrden(dto.ordenId()));
    entity.setProducto(resolveProducto(dto.productoId()));
    DetalleOrden saved = sdk.save(entity);
    return toResponseDto(saved);
  }

  @Override
  @Transactional
  public DetalleOrdenResponseDto update(Long id, DetalleOrdenRequestDto dto) {
    if (dto == null) {
      throw new IllegalArgumentException("DetalleOrdenRequestDto cannot be null");
    }
    sdk.findById(id)
        .orElseThrow(
            () -> new DetalleOrdenNotFoundException("DetalleOrden not found with id: " + id));
    DetalleOrden entity = toEntity(dto);
    entity.setDetalleId(id);
    entity.setOrden(resolveOrden(dto.ordenId()));
    entity.setProducto(resolveProducto(dto.productoId()));
    DetalleOrden updated = sdk.save(entity);
    return toResponseDto(updated);
  }

  private Orden resolveOrden(Long ordenId) {
    if (ordenId == null) {
      throw new DetalleOrdenNotFoundException("Orden not found with id: null");
    }
    return ordenSdk
        .findById(ordenId)
        .orElseThrow(
            () -> new DetalleOrdenNotFoundException("Orden not found with id: " + ordenId));
  }

  private Producto resolveProducto(Long productoId) {
    if (productoId == null) {
      throw new DetalleOrdenNotFoundException("Producto not found with id: null");
    }
    return productoSdk
        .findById(productoId)
        .orElseThrow(
            () -> new DetalleOrdenNotFoundException("Producto not found with id: " + productoId));
  }

  @Override
  public DetalleOrdenProjection findById(Long id) {
    return sdk.findProjectionById(id)
        .orElseThrow(
            () -> new DetalleOrdenNotFoundException("DetalleOrden not found with id: " + id));
  }

  @Override
  public List<DetalleOrdenProjection> findAll() {
    return sdk.findAllProjections();
  }

  @Override
  @Transactional
  public void deleteById(Long id) {
    DetalleOrden entity =
        sdk.findById(id)
            .orElseThrow(
                () -> new DetalleOrdenNotFoundException("DetalleOrden not found with id: " + id));
    sdk.delete(entity);
  }

  private DetalleOrden toEntity(DetalleOrdenRequestDto dto) {
    DetalleOrden entity = new DetalleOrden();
    entity.setCantidad(dto.cantidad());
    entity.setPrecioUnitario(dto.precioUnitario());
    entity.setUsuarioCreacion(dto.usuarioCreacion());
    return entity;
  }

  private DetalleOrdenResponseDto toResponseDto(DetalleOrden entity) {
    return new DetalleOrdenResponseDto(
        entity.getDetalleId(),
        entity.getOrden().getOrdenId(),
        entity.getProducto().getProductoId(),
        entity.getCantidad(),
        entity.getPrecioUnitario(),
        entity.getSubtotal(),
        entity.getUsuarioCreacion());
  }
}
