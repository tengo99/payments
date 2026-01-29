package com.example.payments.domain.discount;

import lombok.Value;

@Value
public class DiscountLine {
    String policyName;     // ex) VIP_FIXED_1000
    String policyType;     // ex) GRADE, PAYMENT_METHOD
    long baseAmount;       // 할인 계산 기준 금액
    long discountAmount;   // 실제 할인액
    Integer ratePercent;   // 퍼센트 할인일 때(10, 5). 고정할인은 null
}
