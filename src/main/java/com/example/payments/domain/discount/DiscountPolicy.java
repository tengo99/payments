package com.example.payments.domain.discount;

import com.example.payments.domain.member.MemberGrade;

public interface DiscountPolicy {
    boolean supports(MemberGrade grade);
    long discountAmount(long originalPrice); // 할인액
}
