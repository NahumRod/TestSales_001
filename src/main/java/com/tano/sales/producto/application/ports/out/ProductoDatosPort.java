package com.tano.sales.producto.application.ports.out;

import com.tano.sales.datos.producto.projection.ProductoProjection;
import com.tano.sales.producto.application.dto.ProductoRequestDto;
import com.tano.sales.producto.application.dto.ProductoResponseDto;
import java.util.List;

public interface ProductoDatosPort {

  ProductoResponseDto save(ProductoRequestDto dto);

  ProductoResponseDto update(Long id, ProductoRequestDto dto);

  ProductoProjection findById(Long id);

  List<ProductoProjection> findAll();

  void deleteById(Long id);
}
