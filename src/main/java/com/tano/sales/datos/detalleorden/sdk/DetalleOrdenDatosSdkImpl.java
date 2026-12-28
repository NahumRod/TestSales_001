package com.tano.sales.datos.detalleorden.sdk;

import com.tano.sales.datos.detalleorden.entity.DetalleOrden;
import com.tano.sales.datos.detalleorden.projection.DetalleOrdenProjection;
import com.tano.sales.datos.detalleorden.repository.DetalleOrdenRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class DetalleOrdenDatosSdkImpl implements DetalleOrdenDatosSdk {

  private final DetalleOrdenRepository repository;

  public DetalleOrdenDatosSdkImpl(DetalleOrdenRepository repository) {
    this.repository = repository;
  }

  @Override
  public DetalleOrden save(DetalleOrden entity) {
    return repository.save(entity);
  }

  @Override
  public Optional<DetalleOrden> findById(Long id) {
    return repository.findById(id);
  }

  @Override
  public Optional<DetalleOrdenProjection> findProjectionById(Long id) {
    return repository.findProjectionById(id);
  }

  @Override
  public List<DetalleOrdenProjection> findAllProjections() {
    return repository.findAllProjections();
  }

  @Override
  public Page<DetalleOrden> findAll(Pageable pageable) {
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
  public void delete(DetalleOrden entity) {
    repository.delete(entity);
  }
}
