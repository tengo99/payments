package com.example.payments.domain.discount;

import com.example.payments.domain.member.MemberGrade;

public class VipFixedDiscountPolicy implements DiscountPolicy {

    @Override
    public boolean supports(MemberGrade grade) {
        return grade == MemberGrade.VIP;
    }

    @Override
    public long discountAmount(long originalPrice) {
        return 1_000L;
    }
}
