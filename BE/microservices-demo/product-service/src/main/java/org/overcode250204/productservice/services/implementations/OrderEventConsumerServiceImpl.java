package org.overcode250204.productservice.services.implementations;

import lombok.RequiredArgsConstructor;
import org.overcode250204.orderservice_common.events.OrderItemEvent;
import org.overcode250204.productservice.entities.Product;
import org.overcode250204.productservice.exception.ResourceNotFoundException;
import org.overcode250204.productservice.repository.ProductRepository;
import org.overcode250204.productservice.services.interfaces.OrderEventConsumerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderEventConsumerServiceImpl implements OrderEventConsumerService {

    private final ProductRepository productRepository;

    @Override
    public boolean reserveStock(List<OrderItemEvent> items) {
        if (items == null || items.isEmpty()) {
            return false;
        }

        for (OrderItemEvent item : items) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + item.getProductId()));
            if (product.getQuantity() < item.getQuantity()) {
                return false;
            }
        }

        for (OrderItemEvent item : items) {
            Product product = productRepository.findById(item.getProductId()).get();
            product.setQuantity(product.getQuantity() - item.getQuantity());
            productRepository.save(product);
        }

        return true;

    }

    @Override
    public void releaseStock(List<OrderItemEvent> items) {
        if (items == null || items.isEmpty()) {
            return;
        }
        for (OrderItemEvent item : items) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + item.getProductId()));
            product.setQuantity(product.getQuantity() + item.getQuantity());
            productRepository.save(product);
        }
    }

}
