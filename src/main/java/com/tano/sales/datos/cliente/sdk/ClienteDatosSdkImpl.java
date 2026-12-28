package com.tano.sales.datos.cliente.sdk;

import com.tano.sales.datos.cliente.entity.Cliente;
import com.tano.sales.datos.cliente.projection.ClienteProjection;
import com.tano.sales.datos.cliente.repository.ClienteRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ClienteDatosSdkImpl implements ClienteDatosSdk {

  private final ClienteRepository repository;

  public ClienteDatosSdkImpl(ClienteRepository repository) {
    this.repository = repository;
  }

  @Override
  public Cliente save(Cliente entity) {
    return repository.save(entity);
  }

  @Override
  public Optional<Cliente> findById(Long id) {
    return repository.findById(id);
  }

  @Override
  public Optional<ClienteProjection> findProjectionById(Long id) {
    return repository.findProjectionById(id);
  }

  @Override
  public List<ClienteProjection> findAllProjections() {
    return repository.findAllProjections();
  }

  @Override
  public Page<Cliente> findAll(Pageable pageable) {
    return repository.findAll(pageable);
  }

  @Override
  public boolean existsById(Long id) {
    return repository.existsById(id);
  }

  @Override
  public void deleteById(Long id) {
    repository.deleteById(id);
  }

  @Override
  public void delete(Cliente entity) {
    repository.delete(entity);
  }
}
