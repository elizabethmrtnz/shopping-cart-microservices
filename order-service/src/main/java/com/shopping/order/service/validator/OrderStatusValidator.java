package com.shopping.order.service.validator;


import com.shopping.common.exception.BusinessException;
import com.shopping.order.enums.OrderStatus;
import org.springframework.stereotype.Component;

@Component
public class OrderStatusValidator {

    public void validatePayment(OrderStatus status) {
        if (status != OrderStatus.CREATED) {
            throw new BusinessException(
                    "CREATED ORDERS",
                    "only created orders can be paid");
        }
    }

    public void validateCancellation(OrderStatus status) {
        if (status == OrderStatus.PAID) {
            throw new BusinessException(
                    "PAID ORDERS",
                    "paid orders can not be cancelled");
        }
    }
}