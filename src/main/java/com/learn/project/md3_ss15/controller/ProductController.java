package com.learn.project.md3_ss15.controller;

import com.learn.project.md3_ss15.model.dto.CreateProductDTO;
import com.learn.project.md3_ss15.model.dto.UpdateProductDTO;
import com.learn.project.md3_ss15.model.entity.Product;
import com.learn.project.md3_ss15.model.response.ApiResponse;
import com.learn.project.md3_ss15.service.IProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final IProductService productService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> getAll() {
        log.info("API: Requesting all products");
        return ResponseEntity.ok(productService.findAll());
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Product>> getByName(@RequestParam String name) {
        log.info("API: Searching for product with name: {}", name);
        return ResponseEntity.ok(productService.findByName(name));
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STAFF')")
    public ResponseEntity<ApiResponse<Product>> create(@Valid @RequestBody CreateProductDTO dto) {
        log.info("API: ADMIN is creating a new product: {}", dto.getName());
        ApiResponse<Product> response = productService.create(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STAFF')")
    public ResponseEntity<ApiResponse<Product>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProductDTO dto) {
        log.info("API: ADMIN is updating product ID: {}", id);
        return ResponseEntity.ok(productService.update(dto, id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STAFF')")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        log.warn("API: ADMIN is deleting product ID: {}", id);
        productService.deleteById(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "Deleted successfully", "Product ID: " + id));
    }
}
