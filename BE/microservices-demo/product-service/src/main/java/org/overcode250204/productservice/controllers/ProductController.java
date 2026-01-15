package org.overcode250204.productservice.controllers;

import jakarta.validation.Valid;
import org.overcode250204.productservice.base.BaseResponse;
import org.overcode250204.productservice.dtos.ProductDTO;
import org.overcode250204.productservice.enums.Category;
import org.overcode250204.productservice.services.interfaces.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.math.BigDecimal;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PreAuthorize("hasRole('SELLER')")
    @PostMapping
    public ResponseEntity<BaseResponse<ProductDTO>> createProduct(@Valid @RequestBody ProductDTO request) throws IOException {
        ProductDTO response = productService.createProduct(request);
        return ResponseEntity.ok(BaseResponse.<ProductDTO>builder().data(response).build());
    }

    @PreAuthorize("hasRole('SELLER')")
    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<ProductDTO>> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductDTO request) {
        ProductDTO response = productService.updateProduct(id, request);
        return ResponseEntity.ok(BaseResponse.<ProductDTO>builder().data(response).build());
    }

    @PreAuthorize("hasRole('SELLER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<ProductDTO>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(BaseResponse.<ProductDTO>builder().build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<ProductDTO>> getProductById(@PathVariable Long id) {
        ProductDTO response = productService.getProductById(id);
        return ResponseEntity.ok(BaseResponse.<ProductDTO>builder().data(response).build());
    }


    @GetMapping
    public ResponseEntity<BaseResponse<Page<ProductDTO>>> getAllProducts(Pageable pageable) {
        Page<ProductDTO> page = productService.getAllProducts(pageable);
        return ResponseEntity.ok(BaseResponse.<Page<ProductDTO>>builder().data(page).build());
    }

    @GetMapping("/search")
    public ResponseEntity<BaseResponse<Page<ProductDTO>>> searchProducts(
            @RequestParam String name,
            Pageable pageable) {
        Page<ProductDTO> page = productService.searchProducts(name, pageable);
        return ResponseEntity.ok(BaseResponse.<Page<ProductDTO>>builder().data(page).build());
    }

    @GetMapping("/filter")
    public ResponseEntity<BaseResponse<Page<ProductDTO>>> filterProducts(
            @RequestParam Category category,
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice,
            Pageable pageable) {
        Page<ProductDTO> page = productService.filerProducts(category, minPrice, maxPrice, pageable);
        return ResponseEntity.ok(BaseResponse.<Page<ProductDTO>>builder().data(page).build());
    }
}
