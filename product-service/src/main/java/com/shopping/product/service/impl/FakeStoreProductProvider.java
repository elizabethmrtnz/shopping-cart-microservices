package com.shopping.product.service.impl;


import com.shopping.common.exception.ExternalServiceException;
import com.shopping.product.client.FakeStoreClient;
import com.shopping.product.dto.ProductResponseDto;
import com.shopping.product.service.ProductProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component
@RequiredArgsConstructor
@Slf4j
public class FakeStoreProductProvider implements ProductProvider {

    private final FakeStoreClient client;

    @Override
    public List<ProductResponseDto> getAllProducts() {
        try {
            return client.getAllProducts();
        } catch (Exception ex) {
            log.error("Error calling FakeStore API", ex);
            throw new ExternalServiceException("Error retrieving products");
        }
    }

    @Override
    public ProductResponseDto getProductById(Long id) {
        try {
            return client.getProduct(id);
        } catch (Exception ex) {
            log.error("Error retrieving product {}", id, ex);
            throw new ExternalServiceException("Error retrieving product");
        }
    }
}
