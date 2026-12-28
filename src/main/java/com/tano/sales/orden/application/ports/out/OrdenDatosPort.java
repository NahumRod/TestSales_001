package com.tano.sales.orden.application.ports.out;

import com.tano.sales.datos.orden.projection.OrdenProjection;
import com.tano.sales.orden.application.dto.OrdenRequestDto;
import com.tano.sales.orden.application.dto.OrdenResponseDto;
import java.util.List;

public interface OrdenDatosPort {

  OrdenResponseDto save(OrdenRequestDto dto);

  OrdenResponseDto update(Long id, OrdenRequestDto dto);

  OrdenProjection findById(Long id);

  List<OrdenProjection> findAll();

  void deleteById(Long id);
}
