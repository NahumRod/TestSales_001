package com.tano.sales.producto.adapters.in.web.v2;

import com.tano.sales.common.web.ApiResponse;
import com.tano.sales.producto.adapters.in.web.v2.dto.ProductoV2Request;
import com.tano.sales.producto.adapters.in.web.v2.dto.ProductoV2View;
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
@RequestMapping("/v2/productos")
public class ProductoV2Controller {

  private final ProductoApiPort apiPort;

  public ProductoV2Controller(ProductoApiPort apiPort) {
    this.apiPort = apiPort;
  }

  @PostMapping
  public ResponseEntity<ApiResponse<ProductoV2View>> save(@RequestBody ProductoV2Request request) {
    ProductoResponseDto saved = apiPort.save(toRequestDto(request));
    return ResponseEntity.ok(ApiResponse.single(ProductoV2View.from(saved)));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<ProductoV2View>> update(
      @PathVariable Long id, @RequestBody ProductoV2Request request) {
    ProductoResponseDto updated = apiPort.update(id, toRequestDto(request));
    return ResponseEntity.ok(ApiResponse.single(ProductoV2View.from(updated)));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<ProductoV2View>> findById(@PathVariable Long id) {
    return ResponseEntity.ok(ApiResponse.single(ProductoV2View.from(apiPort.findById(id))));
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<ProductoV2View>>> findAll() {
    List<ProductoV2View> views = apiPort.findAll().stream().map(ProductoV2View::from).toList();
    return ResponseEntity.ok(ApiResponse.list(views));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteById(@PathVariable Long id) {
    apiPort.deleteById(id);
    return ResponseEntity.noContent().build();
  }

  private ProductoRequestDto toRequestDto(ProductoV2Request request) {
    return new ProductoRequestDto(
        request.name(),
        request.description(),
        request.unitPrice(),
        request.category(),
        request.stock(),
        request.status(),
        request.createdBy());
  }
}
