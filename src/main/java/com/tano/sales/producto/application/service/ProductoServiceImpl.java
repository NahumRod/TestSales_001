package com.tano.sales.producto.application.service;

import com.tano.sales.datos.producto.projection.ProductoProjection;
import com.tano.sales.producto.application.dto.ProductoRequestDto;
import com.tano.sales.producto.application.dto.ProductoResponseDto;
import com.tano.sales.producto.application.ports.in.ProductoApiPort;
import com.tano.sales.producto.application.ports.out.ProductoDatosPort;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductoServiceImpl implements ProductoApiPort {

  private final ProductoDatosPort datosPort;

  public ProductoServiceImpl(ProductoDatosPort datosPort) {
    this.datosPort = datosPort;
  }

  @Override
  public ProductoResponseDto save(ProductoRequestDto dto) {
    return datosPort.save(dto);
  }

  @Override
  public ProductoResponseDto update(Long id, ProductoRequestDto dto) {
    return datosPort.update(id, dto);
  }

  @Override
  public ProductoProjection findById(Long id) {
    return datosPort.findById(id);
  }

  @Override
  public List<ProductoProjection> findAll() {
    return datosPort.findAll();
  }

  @Override
  public void deleteById(Long id) {
    datosPort.deleteById(id);
  }
}
