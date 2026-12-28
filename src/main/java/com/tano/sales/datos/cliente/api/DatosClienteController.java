package com.tano.sales.datos.cliente.api;

import com.tano.sales.datos.cliente.entity.Cliente;
import com.tano.sales.datos.cliente.sdk.ClienteDatosSdk;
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
@RequestMapping("/datos/v1/clientes")
public class DatosClienteController {

  private final ClienteDatosSdk sdk;

  public DatosClienteController(ClienteDatosSdk sdk) {
    this.sdk = sdk;
  }

  @PostMapping
  public ResponseEntity<Cliente> save(@RequestBody Cliente entity) {
    return ResponseEntity.ok(sdk.save(entity));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Cliente> update(@PathVariable Long id, @RequestBody Cliente entity) {
    entity.setClienteId(id);
    return ResponseEntity.ok(sdk.save(entity));
  }

  @GetMapping
  public ResponseEntity<Page<Cliente>> findAll(Pageable pageable) {
    return ResponseEntity.ok(sdk.findAll(pageable));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Cliente> findById(@PathVariable Long id) {
    return ResponseEntity.ok(
        sdk.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Cliente not found with id: " + id)));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteById(@PathVariable Long id) {
    if (!sdk.existsById(id)) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente not found with id: " + id);
    }
    sdk.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
