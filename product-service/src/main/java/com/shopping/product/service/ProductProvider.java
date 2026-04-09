package com.shopping.product.service;


import com.shopping.product.dto.ProductResponseDto;

import java.util.List;

public interface ProductProvider {

    List<ProductResponseDto> getAllProducts();

    ProductResponseDto getProductById(Long id);
}