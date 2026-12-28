package com.tano.sales.datos.detalleorden.sdk;

import com.tano.sales.datos.detalleorden.entity.DetalleOrden;
import com.tano.sales.datos.detalleorden.projection.DetalleOrdenProjection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DetalleOrdenDatosSdk {

  DetalleOrden save(DetalleOrden entity);

  Optional<DetalleOrden> findById(Long id);

  Optional<DetalleOrdenProjection> findProjectionById(Long id);

  List<DetalleOrdenProjection> findAllProjections();

  Page<DetalleOrden> findAll(Pageable pageable);

  boolean existsById(Long id);

  void deleteById(Long id);

  void delete(DetalleOrden entity);
}
