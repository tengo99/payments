package com.example.payments.domain.discount;

import com.example.payments.domain.member.MemberGrade;

import java.util.List;

public class DiscountCalculator {

    private final List<DiscountPolicy> policies;

    public DiscountCalculator(List<DiscountPolicy> policies) {
        this.policies = policies;
    }

    public long calculateFinalPrice(MemberGrade grade, long originalPrice) {
        long discount = policies.stream()
                .filter(p -> p.supports(grade))
                .mapToLong(p -> p.discountAmount(originalPrice))
                .sum();

        return Math.max(0, originalPrice - discount);
    }
}
