package com.example.payments.domain.order;

import com.example.payments.domain.member.MemberGrade;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderDiscountSnapshot {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Order order;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MemberGrade memberGrade;

    @Column(nullable = false)
    private String policyName;   // VIP_FIXED_1000, VVIP_RATE_10PCT, POINT_EXTRA_5PCT

    @Column(nullable = false)
    private String policyType;   // GRADE, PAYMENT_METHOD

    @Column(nullable = false)
    private long baseAmount;     // 할인 계산 기준 금액

    @Column(nullable = false)
    private long discountAmount; // 할인액

    @Column(nullable = true)
    private Integer ratePercent; // 퍼센트면 10,5 / 고정할인은 null

    public static OrderDiscountSnapshot of(
            Order order,
            MemberGrade memberGrade,
            String policyName,
            String policyType,
            long baseAmount,
            long discountAmount,
            Integer ratePercent
    ) {
        OrderDiscountSnapshot s = new OrderDiscountSnapshot();
        s.order = order;
        s.memberGrade = memberGrade;
        s.policyName = policyName;
        s.policyType = policyType;
        s.baseAmount = baseAmount;
        s.discountAmount = discountAmount;
        s.ratePercent = ratePercent;
        return s;
    }
}
