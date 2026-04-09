package com.shopping.product.service.mapper;


import com.shopping.product.dto.ProductResponseDto;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponseDto map(ProductResponseDto dto) {
        return dto;
    }
}