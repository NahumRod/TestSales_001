package com.tano.sales.datos.orden.sdk;

import com.tano.sales.datos.orden.entity.Orden;
import com.tano.sales.datos.orden.projection.OrdenProjection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrdenDatosSdk {

  Orden save(Orden entity);

  Optional<Orden> findById(Long id);

  Optional<OrdenProjection> findProjectionById(Long id);

  List<OrdenProjection> findAllProjections();

  Page<Orden> findAll(Pageable pageable);

  boolean existsById(Long id);

  void deleteById(Long id);

  void delete(Orden entity);
}
