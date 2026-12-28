package com.tano.sales.producto.adapters.out.datos;

import com.tano.sales.datos.producto.entity.Producto;
import com.tano.sales.datos.producto.projection.ProductoProjection;
import com.tano.sales.datos.producto.sdk.ProductoDatosSdk;
import com.tano.sales.producto.application.dto.ProductoRequestDto;
import com.tano.sales.producto.application.dto.ProductoResponseDto;
import com.tano.sales.producto.application.ports.out.ProductoDatosPort;
import com.tano.sales.producto.domain.exceptions.ProductoNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductoDatosAdapter implements ProductoDatosPort {

  private final ProductoDatosSdk sdk;

  public ProductoDatosAdapter(ProductoDatosSdk sdk) {
    this.sdk = sdk;
  }

  @Override
  @Transactional
  public ProductoResponseDto save(ProductoRequestDto dto) {
    Producto entity = toEntity(dto);
    Producto saved = sdk.save(entity);
    return toResponseDto(saved);
  }

  @Override
  @Transactional
  public ProductoResponseDto update(Long id, ProductoRequestDto dto) {
    if (!sdk.existsById(id)) {
      throw new ProductoNotFoundException("Producto not found with id: " + id);
    }
    Producto entity = toEntity(dto);
    entity.setProductoId(id);
    Producto updated = sdk.save(entity);
    return toResponseDto(updated);
  }

  @Override
  public ProductoProjection findById(Long id) {
    return sdk.findProjectionById(id)
        .orElseThrow(() -> new ProductoNotFoundException("Producto not found with id: " + id));
  }

  @Override
  public List<ProductoProjection> findAll() {
    return sdk.findAllProjections();
  }

  @Override
  @Transactional
  public void deleteById(Long id) {
    if (!sdk.existsById(id)) {
      throw new ProductoNotFoundException("Producto not found with id: " + id);
    }
    sdk.deleteById(id);
  }

  private Producto toEntity(ProductoRequestDto dto) {
    Producto entity = new Producto();
    entity.setNombre(dto.nombre());
    entity.setDescripcion(dto.descripcion());
    entity.setPrecioUnitario(dto.precioUnitario());
    entity.setCategoria(dto.categoria());
    entity.setStock(dto.stock());
    entity.setEstado(dto.estado());
    entity.setUsuarioCreacion(dto.usuarioCreacion());
    return entity;
  }

  private ProductoResponseDto toResponseDto(Producto entity) {
    return new ProductoResponseDto(
        entity.getProductoId(),
        entity.getNombre(),
        entity.getDescripcion(),
        entity.getPrecioUnitario(),
        entity.getCategoria(),
        entity.getStock(),
        entity.getEstado(),
        entity.getFechaAlta(),
        entity.getUsuarioCreacion());
  }
}
