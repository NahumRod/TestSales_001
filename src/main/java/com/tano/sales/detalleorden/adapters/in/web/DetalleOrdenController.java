package com.tano.sales.detalleorden.adapters.in.web;

import com.tano.sales.datos.detalleorden.projection.DetalleOrdenProjection;
import com.tano.sales.detalleorden.application.dto.DetalleOrdenRequestDto;
import com.tano.sales.detalleorden.application.dto.DetalleOrdenResponseDto;
import com.tano.sales.detalleorden.application.ports.in.DetalleOrdenApiPort;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/detalleorden")
public class DetalleOrdenController {

  private final DetalleOrdenApiPort apiPort;

  public DetalleOrdenController(DetalleOrdenApiPort apiPort) {
    this.apiPort = apiPort;
  }

  @PostMapping
  public ResponseEntity<DetalleOrdenResponseDto> save(@RequestBody DetalleOrdenRequestDto dto) {
    return ResponseEntity.ok(apiPort.save(dto));
  }

  @PutMapping("/{id}")
  public ResponseEntity<DetalleOrdenResponseDto> update(
      @PathVariable Long id, @RequestBody DetalleOrdenRequestDto dto) {
    return ResponseEntity.ok(apiPort.update(id, dto));
  }

  @GetMapping("/{id}")
  public ResponseEntity<DetalleOrdenProjection> findById(@PathVariable Long id) {
    return ResponseEntity.ok(apiPort.findById(id));
  }

  @GetMapping
  public ResponseEntity<List<DetalleOrdenProjection>> findAll() {
    return ResponseEntity.ok(apiPort.findAll());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteById(@PathVariable Long id) {
    apiPort.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
