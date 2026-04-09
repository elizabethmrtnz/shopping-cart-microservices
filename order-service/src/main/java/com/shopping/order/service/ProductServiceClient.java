package com.shopping.order.service;


import com.shopping.order.dto.ProductDto;

public interface ProductServiceClient {
    ProductDto getProduct(Long productId);
}