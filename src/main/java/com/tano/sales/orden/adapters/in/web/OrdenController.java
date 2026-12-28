package com.tano.sales.orden.adapters.in.web;

import com.tano.sales.datos.orden.projection.OrdenProjection;
import com.tano.sales.orden.application.dto.OrdenRequestDto;
import com.tano.sales.orden.application.dto.OrdenResponseDto;
import com.tano.sales.orden.application.ports.in.OrdenApiPort;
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
@RequestMapping("/v1/ordenes")
public class OrdenController {

  private final OrdenApiPort apiPort;

  public OrdenController(OrdenApiPort apiPort) {
    this.apiPort = apiPort;
  }

  @PostMapping
  public ResponseEntity<OrdenResponseDto> save(@RequestBody OrdenRequestDto dto) {
    return ResponseEntity.ok(apiPort.save(dto));
  }

  @PutMapping("/{id}")
  public ResponseEntity<OrdenResponseDto> update(
      @PathVariable Long id, @RequestBody OrdenRequestDto dto) {
    return ResponseEntity.ok(apiPort.update(id, dto));
  }

  @GetMapping("/{id}")
  public ResponseEntity<OrdenProjection> findById(@PathVariable Long id) {
    return ResponseEntity.ok(apiPort.findById(id));
  }

  @GetMapping
  public ResponseEntity<List<OrdenProjection>> findAll() {
    return ResponseEntity.ok(apiPort.findAll());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteById(@PathVariable Long id) {
    apiPort.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
