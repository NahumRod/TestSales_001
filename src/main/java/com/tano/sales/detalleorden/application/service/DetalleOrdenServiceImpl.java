package com.tano.sales.detalleorden.application.service;

import com.tano.sales.datos.detalleorden.projection.DetalleOrdenProjection;
import com.tano.sales.detalleorden.application.dto.DetalleOrdenRequestDto;
import com.tano.sales.detalleorden.application.dto.DetalleOrdenResponseDto;
import com.tano.sales.detalleorden.application.ports.in.DetalleOrdenApiPort;
import com.tano.sales.detalleorden.application.ports.out.DetalleOrdenDatosPort;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DetalleOrdenServiceImpl implements DetalleOrdenApiPort {

  private final DetalleOrdenDatosPort datosPort;

  public DetalleOrdenServiceImpl(DetalleOrdenDatosPort datosPort) {
    this.datosPort = datosPort;
  }

  @Override
  public DetalleOrdenResponseDto save(DetalleOrdenRequestDto dto) {
    return datosPort.save(dto);
  }

  @Override
  public DetalleOrdenResponseDto update(Long id, DetalleOrdenRequestDto dto) {
    return datosPort.update(id, dto);
  }

  @Override
  public DetalleOrdenProjection findById(Long id) {
    return datosPort.findById(id);
  }

  @Override
  public List<DetalleOrdenProjection> findAll() {
    return datosPort.findAll();
  }

  @Override
  public void deleteById(Long id) {
    datosPort.deleteById(id);
  }
}
