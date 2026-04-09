package com.shopping.order.service.validator;

import com.shopping.common.exception.BusinessException;
import com.shopping.order.dto.OrderItemRequestDto;
import com.shopping.order.dto.OrderRequestDto;

import com.shopping.order.dto.ProductDto;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class OrderValidator {
    public void validate(OrderRequestDto request) {

        if (request.getCustomerId() == null) {
            throw new BusinessException(
                    "CUSTOMER_ID REQUIRED",
                    "customer id is required");
        }

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new BusinessException(
                    "ORDER NOT EMPTY",
                    "order must contain items");
        }
    }

    public BigDecimal calculateSubtotal(ProductDto product, OrderItemRequestDto item) {

        if (product.getPrice() == null) {
            throw new IllegalStateException("Product price is null");
        }

        return product.getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()));
    }
}
