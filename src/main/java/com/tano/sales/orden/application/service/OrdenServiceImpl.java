package com.tano.sales.orden.application.service;

import com.tano.sales.datos.orden.projection.OrdenProjection;
import com.tano.sales.orden.application.dto.OrdenRequestDto;
import com.tano.sales.orden.application.dto.OrdenResponseDto;
import com.tano.sales.orden.application.ports.in.OrdenApiPort;
import com.tano.sales.orden.application.ports.out.OrdenDatosPort;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class OrdenServiceImpl implements OrdenApiPort {

  private final OrdenDatosPort datosPort;

  public OrdenServiceImpl(OrdenDatosPort datosPort) {
    this.datosPort = datosPort;
  }

  @Override
  public OrdenResponseDto save(OrdenRequestDto dto) {
    return datosPort.save(dto);
  }

  @Override
  public OrdenResponseDto update(Long id, OrdenRequestDto dto) {
    return datosPort.update(id, dto);
  }

  @Override
  public OrdenProjection findById(Long id) {
    return datosPort.findById(id);
  }

  @Override
  public List<OrdenProjection> findAll() {
    return datosPort.findAll();
  }

  @Override
  public void deleteById(Long id) {
    datosPort.deleteById(id);
  }
}
