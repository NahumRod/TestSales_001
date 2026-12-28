package com.tano.sales.cliente.adapters.in.web;

import com.tano.sales.cliente.application.dto.ClienteRequestDto;
import com.tano.sales.cliente.application.dto.ClienteResponseDto;
import com.tano.sales.cliente.application.ports.in.ClienteApiPort;
import com.tano.sales.datos.cliente.projection.ClienteProjection;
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
@RequestMapping("/v1/clientes")
public class ClienteController {

  private final ClienteApiPort apiPort;

  public ClienteController(ClienteApiPort apiPort) {
    this.apiPort = apiPort;
  }

  @PostMapping
  public ResponseEntity<ClienteResponseDto> save(@RequestBody ClienteRequestDto dto) {
    return ResponseEntity.ok(apiPort.save(dto));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ClienteResponseDto> update(
      @PathVariable Long id, @RequestBody ClienteRequestDto dto) {
    return ResponseEntity.ok(apiPort.update(id, dto));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ClienteProjection> findById(@PathVariable Long id) {
    return ResponseEntity.ok(apiPort.findById(id));
  }

  @GetMapping
  public ResponseEntity<List<ClienteProjection>> findAll() {
    return ResponseEntity.ok(apiPort.findAll());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteById(@PathVariable Long id) {
    apiPort.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
