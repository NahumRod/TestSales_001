package com.tano.sales.datos.orden.sdk;

import com.tano.sales.datos.orden.entity.Orden;
import com.tano.sales.datos.orden.projection.OrdenProjection;
import com.tano.sales.datos.orden.repository.OrdenRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class OrdenDatosSdkImpl implements OrdenDatosSdk {

  private final OrdenRepository repository;

  public OrdenDatosSdkImpl(OrdenRepository repository) {
    this.repository = repository;
  }

  @Override
  public Orden save(Orden entity) {
    return repository.save(entity);
  }

  @Override
  public Optional<Orden> findById(Long id) {
    return repository.findById(id);
  }

  @Override
  public Optional<OrdenProjection> findProjectionById(Long id) {
    return repository.findProjectionById(id);
  }

  @Override
  public List<OrdenProjection> findAllProjections() {
    return repository.findAllProjections();
  }

  @Override
  public Page<Orden> findAll(Pageable pageable) {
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
  public void delete(Orden entity) {
    repository.delete(entity);
  }
}
