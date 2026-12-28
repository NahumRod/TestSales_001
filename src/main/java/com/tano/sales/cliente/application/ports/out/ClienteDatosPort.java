package com.tano.sales.cliente.application.ports.out;

import com.tano.sales.cliente.application.dto.ClienteRequestDto;
import com.tano.sales.cliente.application.dto.ClienteResponseDto;
import com.tano.sales.datos.cliente.projection.ClienteProjection;
import java.util.List;

public interface ClienteDatosPort {

  ClienteResponseDto save(ClienteRequestDto dto);

  ClienteResponseDto update(Long id, ClienteRequestDto dto);

  ClienteProjection findById(Long id);

  List<ClienteProjection> findAll();

  void deleteById(Long id);
}
