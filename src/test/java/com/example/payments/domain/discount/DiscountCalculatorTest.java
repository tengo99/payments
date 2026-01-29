package com.example.payments.domain.discount;

import com.example.payments.domain.member.MemberGrade;
import com.example.payments.domain.order.PaymentMethod;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscountCalculatorTest {

    private final DiscountCalculator calc = new DiscountCalculator();

    @Test
    void vip_discount_is_fixed_1000() {
        DiscountResult r = calc.calculate(MemberGrade.VIP, PaymentMethod.CREDIT_CARD, 10_000);
        assertEquals(9_000, r.getFinalPrice());
        assertEquals(1, r.getLines().size());
        assertEquals("VIP_FIXED_1000", r.getLines().get(0).getPolicyName());
        assertEquals(1_000, r.getLines().get(0).getDiscountAmount());
    }

    @Test
    void vvip_discount_is_10_percent() {
        DiscountResult r = calc.calculate(MemberGrade.VVIP, PaymentMethod.CREDIT_CARD, 10_000);
        assertEquals(9_000, r.getFinalPrice());
        assertEquals(1, r.getLines().size());
        assertEquals("VVIP_RATE_10PCT", r.getLines().get(0).getPolicyName());
        assertEquals(1_000, r.getLines().get(0).getDiscountAmount());
    }

    @Test
    void normal_has_no_discount() {
        DiscountResult r = calc.calculate(MemberGrade.NORMAL, PaymentMethod.CREDIT_CARD, 10_000);
        assertEquals(10_000, r.getFinalPrice());
        assertEquals(0, r.getLines().size());
    }

    @Test
    void vip_and_point_discount_are_applied_in_order() {
        // 10,000 -> VIP 1,000 할인 후 9,000
        // POINT 추가 5% 할인(9,000의 5% = 450) => 8,550
        DiscountResult r = calc.calculate(MemberGrade.VIP, PaymentMethod.POINT, 10_000);

        assertEquals(8_550, r.getFinalPrice());
        assertEquals(2, r.getLines().size());

        assertEquals("VIP_FIXED_1000", r.getLines().get(0).getPolicyName());
        assertEquals(1_000, r.getLines().get(0).getDiscountAmount());

        assertEquals("POINT_EXTRA_5PCT", r.getLines().get(1).getPolicyName());
        assertEquals(450, r.getLines().get(1).getDiscountAmount());
    }
}
