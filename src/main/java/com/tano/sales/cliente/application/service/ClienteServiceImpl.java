package com.tano.sales.cliente.application.service;

import com.tano.sales.cliente.application.dto.ClienteRequestDto;
import com.tano.sales.cliente.application.dto.ClienteResponseDto;
import com.tano.sales.cliente.application.ports.in.ClienteApiPort;
import com.tano.sales.cliente.application.ports.out.ClienteDatosPort;
import com.tano.sales.datos.cliente.projection.ClienteProjection;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ClienteServiceImpl implements ClienteApiPort {

  private final ClienteDatosPort datosPort;

  public ClienteServiceImpl(ClienteDatosPort datosPort) {
    this.datosPort = datosPort;
  }

  @Override
  public ClienteResponseDto save(ClienteRequestDto dto) {
    return datosPort.save(dto);
  }

  @Override
  public ClienteResponseDto update(Long id, ClienteRequestDto dto) {
    return datosPort.update(id, dto);
  }

  @Override
  public ClienteProjection findById(Long id) {
    return datosPort.findById(id);
  }

  @Override
  public List<ClienteProjection> findAll() {
    return datosPort.findAll();
  }

  @Override
  public void deleteById(Long id) {
    datosPort.deleteById(id);
  }
}
