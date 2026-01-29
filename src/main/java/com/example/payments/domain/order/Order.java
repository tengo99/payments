package com.example.payments.domain.order;

import com.example.payments.domain.member.Member;
import com.example.payments.domain.member.MemberGrade;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "orders")
public class Order {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 주문 정보
    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private long originalPrice;

    // 요구사항: 주문에 회원 정보 포함
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Member member;

    // 결제 저장에 필요한 스냅샷(결제 당시 등급)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MemberGrade memberGradeAtOrder;

    // 결제 결과
    @Column(nullable = false)
    private long finalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod paymentMethod;

    @Column(nullable = false)
    private LocalDateTime paidAt;

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private java.util.List<OrderDiscountSnapshot> discountSnapshots = new java.util.ArrayList<>();

    public static Order paid(
            Member member,
            String productName,
            long originalPrice,
            long finalPrice,
            PaymentMethod paymentMethod,
            LocalDateTime paidAt
    ) {
        Order o = new Order();
        o.member = member;
        o.productName = productName;
        o.originalPrice = originalPrice;
        o.finalPrice = finalPrice;
        o.paymentMethod = paymentMethod;
        o.paidAt = paidAt;
        o.memberGradeAtOrder = member.getGrade(); // 결제 당시 등급 스냅샷
        return o;
    }

    public void addDiscountSnapshot(OrderDiscountSnapshot snapshot) {
        this.discountSnapshots.add(snapshot);
    }

}
