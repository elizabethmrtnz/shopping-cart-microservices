package com.shopping.product.service;

import com.shopping.product.dto.ProductResponseDto;
import com.shopping.product.service.mapper.ProductMapper;
import com.shopping.product.service.validator.ProductValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductProvider productProvider;
    private final ProductValidator validator;
    private final ProductMapper mapper;

    public List<ProductResponseDto> getAllProducts() {

        return productProvider.getAllProducts()
                .stream()
                .map(mapper::map)
                .toList();
    }

    public ProductResponseDto getProductById(Long id) {

        validator.validateId(id);

        return mapper.map(
                productProvider.getProductById(id)
        );
    }
}
