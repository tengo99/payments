package com.example.payments.domain.discount;

import com.example.payments.domain.member.MemberGrade;
import com.example.payments.domain.order.PaymentMethod;

import java.util.ArrayList;
import java.util.List;

public class DiscountCalculator {

    public DiscountResult calculate(
            MemberGrade grade,
            PaymentMethod method,
            long originalPrice
    ) {
        List<DiscountLine> lines = new ArrayList<>();

        long priceAfterGradeDiscount = originalPrice;

        // 등급 할인
        if (grade == MemberGrade.VIP) {
            long discount = 1_000L;
            lines.add(new DiscountLine(
                    "VIP_FIXED_1000",
                    "GRADE",
                    originalPrice,
                    discount,
                    null
            ));
            priceAfterGradeDiscount -= discount;
        }

        if (grade == MemberGrade.VVIP) {
            long discount = Math.round(originalPrice * 0.10);
            lines.add(new DiscountLine(
                    "VVIP_RATE_10PCT",
                    "GRADE",
                    originalPrice,
                    discount,
                    10
            ));
            priceAfterGradeDiscount -= discount;
        }

        priceAfterGradeDiscount = clamp(priceAfterGradeDiscount);

        long finalPrice = priceAfterGradeDiscount;

        // 결제 수단 중복 할인 (포인트 5%)
        if (method == PaymentMethod.POINT) {
            long discount = Math.round(finalPrice * 0.05);
            lines.add(new DiscountLine(
                    "POINT_EXTRA_5PCT",
                    "PAYMENT_METHOD",
                    finalPrice,
                    discount,
                    5
            ));
            finalPrice -= discount;
        }

        finalPrice = clamp(finalPrice);

        return new DiscountResult(finalPrice, lines);
    }

    private long clamp(long value) {
        return Math.max(0, value);
    }
}
