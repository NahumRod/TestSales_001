package com.tano.sales.datos.detalleorden.api;

import com.tano.sales.datos.detalleorden.entity.DetalleOrden;
import com.tano.sales.datos.detalleorden.sdk.DetalleOrdenDatosSdk;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/datos/v1/detalleorden")
public class DatosDetalleOrdenController {

  private final DetalleOrdenDatosSdk sdk;

  public DatosDetalleOrdenController(DetalleOrdenDatosSdk sdk) {
    this.sdk = sdk;
  }

  @PostMapping
  public ResponseEntity<DetalleOrden> save(@RequestBody DetalleOrden entity) {
    return ResponseEntity.ok(sdk.save(entity));
  }

  @PutMapping("/{id}")
  public ResponseEntity<DetalleOrden> update(
      @PathVariable Long id, @RequestBody DetalleOrden entity) {
    entity.setDetalleId(id);
    return ResponseEntity.ok(sdk.save(entity));
  }

  @GetMapping
  public ResponseEntity<Page<DetalleOrden>> findAll(Pageable pageable) {
    return ResponseEntity.ok(sdk.findAll(pageable));
  }

  @GetMapping("/{id}")
  public ResponseEntity<DetalleOrden> findById(@PathVariable Long id) {
    return ResponseEntity.ok(
        sdk.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "DetalleOrden not found with id: " + id)));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteById(@PathVariable Long id) {
    if (!sdk.existsById(id)) {
      throw new ResponseStatusException(
          HttpStatus.NOT_FOUND, "DetalleOrden not found with id: " + id);
    }
    sdk.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
