package com.tano.sales.orden.adapters.out.datos;

import com.tano.sales.datos.cliente.entity.Cliente;
import com.tano.sales.datos.cliente.sdk.ClienteDatosSdk;
import com.tano.sales.datos.orden.entity.Orden;
import com.tano.sales.datos.orden.projection.OrdenProjection;
import com.tano.sales.datos.orden.sdk.OrdenDatosSdk;
import com.tano.sales.orden.application.dto.OrdenRequestDto;
import com.tano.sales.orden.application.dto.OrdenResponseDto;
import com.tano.sales.orden.application.ports.out.OrdenDatosPort;
import com.tano.sales.orden.domain.exceptions.OrdenNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrdenDatosAdapter implements OrdenDatosPort {

  private final OrdenDatosSdk sdk;
  private final ClienteDatosSdk clienteSdk;

  public OrdenDatosAdapter(OrdenDatosSdk sdk, ClienteDatosSdk clienteSdk) {
    this.sdk = sdk;
    this.clienteSdk = clienteSdk;
  }

  @Override
  @Transactional
  public OrdenResponseDto save(OrdenRequestDto dto) {
    Orden entity = toEntity(dto);
    entity.setCliente(resolveCliente(dto.clienteId()));
    Orden saved = sdk.save(entity);
    return toResponseDto(saved);
  }

  @Override
  @Transactional
  public OrdenResponseDto update(Long id, OrdenRequestDto dto) {
    if (!sdk.existsById(id)) {
      throw new OrdenNotFoundException("Orden not found with id: " + id);
    }
    Orden entity = toEntity(dto);
    entity.setOrdenId(id);
    entity.setCliente(resolveCliente(dto.clienteId()));
    Orden updated = sdk.save(entity);
    return toResponseDto(updated);
  }

  private Cliente resolveCliente(Long clienteId) {
    if (clienteId == null) {
      throw new OrdenNotFoundException("Cliente not found with id: null");
    }
    return clienteSdk
        .findById(clienteId)
        .orElseThrow(() -> new OrdenNotFoundException("Cliente not found with id: " + clienteId));
  }

  @Override
  public OrdenProjection findById(Long id) {
    return sdk.findProjectionById(id)
        .orElseThrow(() -> new OrdenNotFoundException("Orden not found with id: " + id));
  }

  @Override
  public List<OrdenProjection> findAll() {
    return sdk.findAllProjections();
  }

  @Override
  @Transactional
  public void deleteById(Long id) {
    if (!sdk.existsById(id)) {
      throw new OrdenNotFoundException("Orden not found with id: " + id);
    }
    sdk.deleteById(id);
  }

  private Orden toEntity(OrdenRequestDto dto) {
    Orden entity = new Orden();
    entity.setFechaOrden(dto.fechaOrden());
    entity.setEstado(dto.estado());
    entity.setTotalOrden(dto.totalOrden());
    entity.setMetodoPago(dto.metodoPago());
    entity.setNotas(dto.notas());
    entity.setUsuarioCreacion(dto.usuarioCreacion());
    return entity;
  }

  private OrdenResponseDto toResponseDto(Orden entity) {
    return new OrdenResponseDto(
        entity.getOrdenId(),
        entity.getCliente().getClienteId(),
        entity.getFechaOrden(),
        entity.getEstado(),
        entity.getTotalOrden(),
        entity.getMetodoPago(),
        entity.getNotas(),
        entity.getUsuarioCreacion());
  }
}
