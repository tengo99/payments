package com.example.payments.api.dto;

import com.example.payments.domain.order.PaymentMethod;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PayOrderRequest {
    @NotNull
    private Long memberId;

    @NotBlank
    private String productName;

    @Min(0)
    private long originalPrice;

    @NotNull
    private PaymentMethod paymentMethod;
}
