package com.tano.sales.cliente.adapters.in.web.v2;

import com.tano.sales.cliente.adapters.in.web.v2.dto.ClienteV2Request;
import com.tano.sales.cliente.adapters.in.web.v2.dto.ClienteV2View;
import com.tano.sales.cliente.application.dto.ClienteRequestDto;
import com.tano.sales.cliente.application.dto.ClienteResponseDto;
import com.tano.sales.cliente.application.ports.in.ClienteApiPort;
import com.tano.sales.common.web.ApiResponse;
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
@RequestMapping("/v2/clientes")
public class ClienteV2Controller {

  private final ClienteApiPort apiPort;

  public ClienteV2Controller(ClienteApiPort apiPort) {
    this.apiPort = apiPort;
  }

  @PostMapping
  public ResponseEntity<ApiResponse<ClienteV2View>> save(@RequestBody ClienteV2Request request) {
    ClienteResponseDto saved = apiPort.save(toRequestDto(request));
    return ResponseEntity.ok(ApiResponse.single(ClienteV2View.from(saved)));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<ClienteV2View>> update(
      @PathVariable Long id, @RequestBody ClienteV2Request request) {
    ClienteResponseDto updated = apiPort.update(id, toRequestDto(request));
    return ResponseEntity.ok(ApiResponse.single(ClienteV2View.from(updated)));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<ClienteV2View>> findById(@PathVariable Long id) {
    return ResponseEntity.ok(ApiResponse.single(ClienteV2View.from(apiPort.findById(id))));
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<ClienteV2View>>> findAll() {
    List<ClienteV2View> views = apiPort.findAll().stream().map(ClienteV2View::from).toList();
    return ResponseEntity.ok(ApiResponse.list(views));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteById(@PathVariable Long id) {
    apiPort.deleteById(id);
    return ResponseEntity.noContent().build();
  }

  private ClienteRequestDto toRequestDto(ClienteV2Request request) {
    return new ClienteRequestDto(
        request.firstName(),
        request.lastName(),
        request.gender(),
        request.dateOfBirth(),
        request.email(),
        request.phone(),
        request.address() == null ? null : request.address().street(),
        request.address() == null ? null : request.address().city(),
        request.address() == null ? null : request.address().postalCode(),
        request.address() == null ? null : request.address().country(),
        request.maritalStatus(),
        request.annualIncome(),
        request.active(),
        request.customerType(),
        request.comments(),
        request.loyaltyPoints(),
        request.riskLevel(),
        request.createdBy());
  }
}
