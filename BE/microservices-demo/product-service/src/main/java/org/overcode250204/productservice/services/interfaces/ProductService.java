package org.overcode250204.productservice.services.interfaces;

import org.overcode250204.productservice.dtos.ProductDTO;
import org.overcode250204.productservice.enums.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.IOException;
import java.math.BigDecimal;

public interface ProductService {
    ProductDTO createProduct(ProductDTO productRequest);

    ProductDTO updateProduct(Long id, ProductDTO productRequest);

    void deleteProduct(Long id);

    ProductDTO getProductById(Long id);

    Page<ProductDTO> getAllProducts(Pageable pageable);

    Page<ProductDTO> searchProducts(String name, Pageable pageable);

    Page<ProductDTO> filerProducts(Category category, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);

}
