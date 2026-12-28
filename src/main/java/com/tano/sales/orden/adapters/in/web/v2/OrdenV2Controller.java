package com.tano.sales.orden.adapters.in.web.v2;

import com.tano.sales.common.web.ApiResponse;
import com.tano.sales.orden.adapters.in.web.v2.dto.OrdenV2Request;
import com.tano.sales.orden.adapters.in.web.v2.dto.OrdenV2View;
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
@RequestMapping("/v2/ordenes")
public class OrdenV2Controller {

  private final OrdenApiPort apiPort;

  public OrdenV2Controller(OrdenApiPort apiPort) {
    this.apiPort = apiPort;
  }

  @PostMapping
  public ResponseEntity<ApiResponse<OrdenV2View>> save(@RequestBody OrdenV2Request request) {
    OrdenResponseDto saved = apiPort.save(toRequestDto(request));
    return ResponseEntity.ok(ApiResponse.single(OrdenV2View.from(saved)));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<OrdenV2View>> update(
      @PathVariable Long id, @RequestBody OrdenV2Request request) {
    OrdenResponseDto updated = apiPort.update(id, toRequestDto(request));
    return ResponseEntity.ok(ApiResponse.single(OrdenV2View.from(updated)));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<OrdenV2View>> findById(@PathVariable Long id) {
    return ResponseEntity.ok(ApiResponse.single(OrdenV2View.from(apiPort.findById(id))));
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<OrdenV2View>>> findAll() {
    List<OrdenV2View> views = apiPort.findAll().stream().map(OrdenV2View::from).toList();
    return ResponseEntity.ok(ApiResponse.list(views));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteById(@PathVariable Long id) {
    apiPort.deleteById(id);
    return ResponseEntity.noContent().build();
  }

  private OrdenRequestDto toRequestDto(OrdenV2Request request) {
    return new OrdenRequestDto(
        request.customerId(),
        request.orderDate(),
        request.status(),
        request.total(),
        request.paymentMethod(),
        request.notes(),
        request.createdBy());
  }
}
