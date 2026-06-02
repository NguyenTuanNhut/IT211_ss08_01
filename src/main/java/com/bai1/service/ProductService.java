package com.bai1.service;

import com.bai1.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role) {

        productRepository.stockIn(sku, quantity);
    }

    public void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role) {

        int updated = productRepository.stockOut(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Không đủ hàng trong kho");
        }
    }

    public String inspectInventory() {
        try {
            Thread.sleep(200);
        } catch (Exception ignored) {}

        return "Inventory inspected";
    }

    public void deleteProduct(
            Long id,
            String username,
            String role) {

        productRepository.deleteById(id);
    }
}