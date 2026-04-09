package com.shopping.product.service.impl;

import com.shopping.product.dto.ProductResponseDto;
import com.shopping.product.service.ProductProvider;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@Primary
public class MockProductProvider implements ProductProvider {

    @Override
    public List<ProductResponseDto> getAllProducts() {

        return List.of(
                ProductResponseDto.builder()
                        .id(1L)
                        .title("Laptop")
                        .price(new BigDecimal("1200.00"))
                        .build(),

                ProductResponseDto.builder()
                        .id(2L)
                        .title("Phone")
                        .price(new BigDecimal("800.00"))
                        .build(),

                ProductResponseDto.builder()
                        .id(3L)
                        .title("Headphones")
                        .price(new BigDecimal("150.00"))
                        .build()
        );
    }

    @Override
    public ProductResponseDto getProductById(Long id) {

        return getAllProducts()
                .stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
}