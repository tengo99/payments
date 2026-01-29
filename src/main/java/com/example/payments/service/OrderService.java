package com.example.payments.service;

import com.example.payments.domain.discount.DiscountCalculator;
import com.example.payments.domain.member.Member;
import com.example.payments.domain.member.MemberRepository;
import com.example.payments.domain.order.Order;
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
                .orElseThrow(() -> new IllegalArgumentException("member not found: " + memberId));

        long finalPrice = discountCalculator.calculateFinalPrice(member.getGrade(), originalPrice);

        Order order = Order.paid(
                member,
                productName,
                originalPrice,
                finalPrice,
                method,
                LocalDateTime.now()
        );

        return orderRepository.save(order);
    }
}
