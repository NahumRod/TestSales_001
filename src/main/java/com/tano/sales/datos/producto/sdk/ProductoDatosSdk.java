package com.tano.sales.datos.producto.sdk;

import com.tano.sales.datos.producto.entity.Producto;
import com.tano.sales.datos.producto.projection.ProductoProjection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductoDatosSdk {

  Producto save(Producto entity);

  Optional<Producto> findById(Long id);

  Optional<ProductoProjection> findProjectionById(Long id);

  List<ProductoProjection> findAllProjections();

  Page<Producto> findAll(Pageable pageable);

  boolean existsById(Long id);

  void deleteById(Long id);

  void delete(Producto entity);
}
