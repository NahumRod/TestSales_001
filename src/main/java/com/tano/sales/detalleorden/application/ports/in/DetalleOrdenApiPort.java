package com.tano.sales.detalleorden.application.ports.in;

import com.tano.sales.datos.detalleorden.projection.DetalleOrdenProjection;
import com.tano.sales.detalleorden.application.dto.DetalleOrdenRequestDto;
import com.tano.sales.detalleorden.application.dto.DetalleOrdenResponseDto;
import java.util.List;

public interface DetalleOrdenApiPort {

  DetalleOrdenResponseDto save(DetalleOrdenRequestDto dto);

  DetalleOrdenResponseDto update(Long id, DetalleOrdenRequestDto dto);

  DetalleOrdenProjection findById(Long id);

  List<DetalleOrdenProjection> findAll();

  void deleteById(Long id);
}
