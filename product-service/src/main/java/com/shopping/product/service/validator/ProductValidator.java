package com.shopping.product.service.validator;


import com.shopping.common.exception.BusinessException;
import org.springframework.stereotype.Component;

@Component
public class ProductValidator {

    public void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new BusinessException(
                    "PRODUCT_ID",
                    "Invalid product id");        }
    }
}