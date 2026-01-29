package com.example.payments.service;

import com.example.payments.domain.discount.DiscountCalculator;
import com.example.payments.domain.discount.DiscountLine;
import com.example.payments.domain.discount.DiscountResult;
import com.example.payments.domain.member.Member;
import com.example.payments.domain.member.MemberRepository;
import com.example.payments.domain.order.Order;
import com.example.payments.domain.order.OrderDiscountSnapshot;
import com.example.payments.domain.order.OrderRepository;
import com.example.payments.domain.order.PaymentMethod;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final MemberRepository memberRepository;
    private final OrderRepository orderRepository;
    private final DiscountCalculator discountCalculator;

    @Transactional
    public Order pay(Long memberId, String productName, long originalPrice, PaymentMethod method) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("member not found"));

        // 할인 계산
        DiscountResult result =
                discountCalculator.calculate(member.getGrade(), method, originalPrice);

        //주문 생성
        Order order = Order.paid(
                member,
                productName,
                originalPrice,
                result.getFinalPrice(),
                method,
                LocalDateTime.now()
        );

        //할인 이력 스냅샷 저장
        for (DiscountLine line : result.getLines()) {
            order.addDiscountSnapshot(
                    OrderDiscountSnapshot.of(
                            order,
                            member.getGrade(),
                            line.getPolicyName(),
                            line.getPolicyType(),
                            line.getBaseAmount(),
                            line.getDiscountAmount(),
                            line.getRatePercent()
                    )
            );
        }

        //주문 + 할인 이력 함께 저장
        return orderRepository.save(order);
    }
}
