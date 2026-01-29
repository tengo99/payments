package com.example.payments.domain.discount;

import com.example.payments.domain.member.MemberGrade;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscountCalculatorTest {

    private final DiscountCalculator calc = new DiscountCalculator(List.of(
            new VipFixedDiscountPolicy(),
            new VvipRateDiscountPolicy()
    ));

    @Test
    void vip_discount_is_fixed_1000() {
        long finalPrice = calc.calculateFinalPrice(MemberGrade.VIP, 10_000);
        assertEquals(9_000, finalPrice);
    }

    @Test
    void vvip_discount_is_10_percent() {
        long finalPrice = calc.calculateFinalPrice(MemberGrade.VVIP, 10_000);
        assertEquals(9_000, finalPrice);
    }

    @Test
    void normal_has_no_discount() {
        long finalPrice = calc.calculateFinalPrice(MemberGrade.NORMAL, 10_000);
        assertEquals(10_000, finalPrice);
    }
}
