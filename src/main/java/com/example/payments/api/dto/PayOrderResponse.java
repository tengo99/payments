package com.example.payments.api.dto;

import com.example.payments.domain.order.Order;
import lombok.Value;

import java.time.LocalDateTime;

@Value
public class PayOrderResponse {
    Long orderId;
    long finalPrice;
    LocalDateTime paidAt;

    public static PayOrderResponse from(Order o) {
        return new PayOrderResponse(o.getId(), o.getFinalPrice(), o.getPaidAt());
    }
}
