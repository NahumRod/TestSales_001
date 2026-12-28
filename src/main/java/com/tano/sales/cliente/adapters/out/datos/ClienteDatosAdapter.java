package com.tano.sales.cliente.adapters.out.datos;

import com.tano.sales.cliente.application.dto.ClienteRequestDto;
import com.tano.sales.cliente.application.dto.ClienteResponseDto;
import com.tano.sales.cliente.application.ports.out.ClienteDatosPort;
import com.tano.sales.cliente.domain.exceptions.ClienteNotFoundException;
import com.tano.sales.datos.cliente.entity.Cliente;
import com.tano.sales.datos.cliente.projection.ClienteProjection;
import com.tano.sales.datos.cliente.sdk.ClienteDatosSdk;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteDatosAdapter implements ClienteDatosPort {

  private final ClienteDatosSdk sdk;

  public ClienteDatosAdapter(ClienteDatosSdk sdk) {
    this.sdk = sdk;
  }

  @Override
  @Transactional
  public ClienteResponseDto save(ClienteRequestDto dto) {
    Cliente entity = toEntity(dto);
    Cliente saved = sdk.save(entity);
    return toResponseDto(saved);
  }

  @Override
  @Transactional
  public ClienteResponseDto update(Long id, ClienteRequestDto dto) {
    if (!sdk.existsById(id)) {
      throw new ClienteNotFoundException("Cliente not found with id: " + id);
    }
    Cliente entity = toEntity(dto);
    entity.setClienteId(id);
    Cliente updated = sdk.save(entity);
    return toResponseDto(updated);
  }

  @Override
  public ClienteProjection findById(Long id) {
    return sdk.findProjectionById(id)
        .orElseThrow(() -> new ClienteNotFoundException("Cliente not found with id: " + id));
  }

  @Override
  public List<ClienteProjection> findAll() {
    return sdk.findAllProjections();
  }

  @Override
  @Transactional
  public void deleteById(Long id) {
    if (!sdk.existsById(id)) {
      throw new ClienteNotFoundException("Cliente not found with id: " + id);
    }
    sdk.deleteById(id);
  }

  private Cliente toEntity(ClienteRequestDto dto) {
    Cliente entity = new Cliente();
    entity.setNombre(dto.nombre());
    entity.setApellido(dto.apellido());
    entity.setGenero(dto.genero());
    entity.setFechaNacimiento(dto.fechaNacimiento());
    entity.setEmail(dto.email());
    entity.setTelefono(dto.telefono());
    entity.setDireccion(dto.direccion());
    entity.setCiudad(dto.ciudad());
    entity.setCodigoPostal(dto.codigoPostal());
    entity.setPais(dto.pais());
    entity.setEstadoCivil(dto.estadoCivil());
    entity.setIngresosAnuales(dto.ingresosAnuales());
    entity.setActivo(dto.activo());
    entity.setTipoCliente(dto.tipoCliente());
    entity.setComentarios(dto.comentarios());
    entity.setPuntosFidelidad(dto.puntosFidelidad());
    entity.setNivelRiesgo(dto.nivelRiesgo());
    entity.setUsuarioCreacion(dto.usuarioCreacion());
    return entity;
  }

  private ClienteResponseDto toResponseDto(Cliente entity) {
    return new ClienteResponseDto(
        entity.getClienteId(),
        entity.getNombre(),
        entity.getApellido(),
        entity.getGenero(),
        entity.getFechaNacimiento(),
        entity.getEmail(),
        entity.getTelefono(),
        entity.getDireccion(),
        entity.getCiudad(),
        entity.getCodigoPostal(),
        entity.getPais(),
        entity.getEstadoCivil(),
        entity.getIngresosAnuales(),
        entity.getFechaRegistro(),
        entity.getActivo(),
        entity.getTipoCliente(),
        entity.getComentarios(),
        entity.getPuntosFidelidad(),
        entity.getNivelRiesgo(),
        entity.getUsuarioCreacion());
  }
}
