package com.tano.sales.producto.adapters.in.web;

import com.tano.sales.datos.producto.projection.ProductoProjection;
import com.tano.sales.producto.application.dto.ProductoRequestDto;
import com.tano.sales.producto.application.dto.ProductoResponseDto;
import com.tano.sales.producto.application.ports.in.ProductoApiPort;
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
@RequestMapping("/v1/productos")
public class ProductoController {

  private final ProductoApiPort apiPort;

  public ProductoController(ProductoApiPort apiPort) {
    this.apiPort = apiPort;
  }

  @PostMapping
  public ResponseEntity<ProductoResponseDto> save(@RequestBody ProductoRequestDto dto) {
    return ResponseEntity.ok(apiPort.save(dto));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ProductoResponseDto> update(
      @PathVariable Long id, @RequestBody ProductoRequestDto dto) {
    return ResponseEntity.ok(apiPort.update(id, dto));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ProductoProjection> findById(@PathVariable Long id) {
    return ResponseEntity.ok(apiPort.findById(id));
  }

  @GetMapping
  public ResponseEntity<List<ProductoProjection>> findAll() {
    return ResponseEntity.ok(apiPort.findAll());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteById(@PathVariable Long id) {
    apiPort.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
