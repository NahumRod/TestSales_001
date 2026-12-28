package com.tano.sales.detalleorden.adapters.in.web.v2;

import com.tano.sales.common.web.ApiResponse;
import com.tano.sales.detalleorden.adapters.in.web.v2.dto.DetalleOrdenV2Request;
import com.tano.sales.detalleorden.adapters.in.web.v2.dto.DetalleOrdenV2View;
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
@RequestMapping("/v2/detalleorden")
public class DetalleOrdenV2Controller {

  private final DetalleOrdenApiPort apiPort;

  public DetalleOrdenV2Controller(DetalleOrdenApiPort apiPort) {
    this.apiPort = apiPort;
  }

  @PostMapping
  public ResponseEntity<ApiResponse<DetalleOrdenV2View>> save(
      @RequestBody DetalleOrdenV2Request request) {
    DetalleOrdenResponseDto saved = apiPort.save(toRequestDto(request));
    return ResponseEntity.ok(ApiResponse.single(DetalleOrdenV2View.from(saved)));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<DetalleOrdenV2View>> update(
      @PathVariable Long id, @RequestBody DetalleOrdenV2Request request) {
    DetalleOrdenResponseDto updated = apiPort.update(id, toRequestDto(request));
    return ResponseEntity.ok(ApiResponse.single(DetalleOrdenV2View.from(updated)));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<DetalleOrdenV2View>> findById(@PathVariable Long id) {
    return ResponseEntity.ok(ApiResponse.single(DetalleOrdenV2View.from(apiPort.findById(id))));
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<DetalleOrdenV2View>>> findAll() {
    List<DetalleOrdenV2View> views =
        apiPort.findAll().stream().map(DetalleOrdenV2View::from).toList();
    return ResponseEntity.ok(ApiResponse.list(views));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteById(@PathVariable Long id) {
    apiPort.deleteById(id);
    return ResponseEntity.noContent().build();
  }

  private DetalleOrdenRequestDto toRequestDto(DetalleOrdenV2Request request) {
    return new DetalleOrdenRequestDto(
        request.orderId(),
        request.productId(),
        request.quantity(),
        request.unitPrice(),
        request.createdBy());
  }
}
