package com.tano.sales.datos.cliente.sdk;

import com.tano.sales.datos.cliente.entity.Cliente;
import com.tano.sales.datos.cliente.projection.ClienteProjection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ClienteDatosSdk {

  Cliente save(Cliente entity);

  Optional<Cliente> findById(Long id);

  Optional<ClienteProjection> findProjectionById(Long id);

  List<ClienteProjection> findAllProjections();

  Page<Cliente> findAll(Pageable pageable);

  boolean existsById(Long id);

  void deleteById(Long id);

  void delete(Cliente entity);
}
