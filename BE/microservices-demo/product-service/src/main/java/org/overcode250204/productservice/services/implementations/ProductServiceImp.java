package org.overcode250204.productservice.services.implementations;

import lombok.RequiredArgsConstructor;
import org.overcode250204.orderservice_common.events.PaymentEvent;
import org.overcode250204.productservice.dtos.ProductDTO;
import org.overcode250204.productservice.entities.Product;
import org.overcode250204.productservice.enums.Category;
import org.overcode250204.productservice.exception.ResourceNotFoundException;
import org.overcode250204.productservice.mapper.ProductMapper;
import org.overcode250204.productservice.repository.ProductRepository;
import org.overcode250204.productservice.services.interfaces.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {

    private final ProductRepository productRepository;


    private final ProductMapper productMapper;

    @Override
    public ProductDTO createProduct(ProductDTO productRequest) {
        Product product = productMapper.toEntity(productRequest);
        product = productRepository.save(product);
        return productMapper.toResponse(product);
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductDTO productRequest) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));

        productMapper.updateProduct(productRequest, existingProduct);
        existingProduct = productRepository.save(existingProduct);

        return productMapper.toResponse(existingProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        if(!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found: " + id);
        }
        productRepository.deleteById(id);
    }

    @Override
    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        return productMapper.toResponse(product);
    }

    @Override
    public Page<ProductDTO> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable).map(productMapper::toResponse);
    }

    @Override
    public Page<ProductDTO> searchProducts(String name, Pageable pageable) {
        return productRepository.findProductByNameContaining(name, pageable).map(productMapper::toResponse);
    }

    @Override
    public Page<ProductDTO> filerProducts(Category category, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        return productRepository
                .findByCategoryAndPriceBetween(category, minPrice, maxPrice, pageable)
                .map(productMapper::toResponse);
    }
}
