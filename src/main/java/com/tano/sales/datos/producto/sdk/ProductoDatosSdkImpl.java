package com.tano.sales.datos.producto.sdk;

import com.tano.sales.datos.producto.entity.Producto;
import com.tano.sales.datos.producto.projection.ProductoProjection;
import com.tano.sales.datos.producto.repository.ProductoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductoDatosSdkImpl implements ProductoDatosSdk {

  private final ProductoRepository repository;

  public ProductoDatosSdkImpl(ProductoRepository repository) {
    this.repository = repository;
  }

  @Override
  public Producto save(Producto entity) {
    return repository.save(entity);
  }

  @Override
  public Optional<Producto> findById(Long id) {
    return repository.findById(id);
  }

  @Override
  public Optional<ProductoProjection> findProjectionById(Long id) {
    return repository.findProjectionById(id);
  }

  @Override
  public List<ProductoProjection> findAllProjections() {
    return repository.findAllProjections();
  }

  @Override
  public Page<Producto> findAll(Pageable pageable) {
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
  public void delete(Producto entity) {
    repository.delete(entity);
  }
}
