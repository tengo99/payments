package com.example.payments.domain.discount;

import com.example.payments.domain.member.MemberGrade;

public class VvipRateDiscountPolicy implements DiscountPolicy {

    @Override
    public boolean supports(MemberGrade grade) {
        return grade == MemberGrade.VVIP;
    }

    @Override
    public long discountAmount(long originalPrice) {
        return Math.round(originalPrice * 0.10);
    }
}
