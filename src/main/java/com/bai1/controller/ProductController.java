package com.bai1.controller;

import com.bai1.dto.StockRequestDto;
import com.bai1.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestBody @Valid StockRequestDto dto,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        productService.stockIn(
                dto.getSku(),
                dto.getQuantity(),
                username,
                role);

        return ResponseEntity.ok("Success");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestBody @Valid StockRequestDto dto,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        productService.stockOut(
                dto.getSku(),
                dto.getQuantity(),
                username,
                role);

        return ResponseEntity.ok("Success");
    }

    @GetMapping("/inspect")
    public String inspect() {
        return productService.inspectInventory();
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        productService.deleteProduct(
                id,
                username,
                role);
    }
}