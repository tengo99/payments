package com.example.payments.service;

import com.example.payments.domain.member.Member;
import com.example.payments.domain.member.MemberGrade;
import com.example.payments.domain.member.MemberRepository;
import com.example.payments.domain.order.Order;
import com.example.payments.domain.order.OrderRepository;
import com.example.payments.domain.order.PaymentMethod;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
class OrderDiscountSnapshotIntegrityTest {

    @Autowired
    OrderService orderService;

    @Autowired
    MemberRepository memberRepository;

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    EntityManager em;

    @Test
    void discount_snapshot_should_remain_unchanged_even_if_policy_changes() {
        // given
        Member member = memberRepository.save(new Member(MemberGrade.VIP));

        // when
        Order order = orderService.pay(
                member.getId(),
                "keyboard",
                10_000,
                PaymentMethod.POINT
        );

        em.flush();
        em.clear();

        // then
        Order savedOrder = orderRepository.findById(order.getId()).orElseThrow();

        assertEquals(2, savedOrder.getDiscountSnapshots().size());

        assertEquals("VIP_FIXED_1000",
                savedOrder.getDiscountSnapshots().get(0).getPolicyName());
        assertEquals(1_000,
                savedOrder.getDiscountSnapshots().get(0).getDiscountAmount());

        assertEquals("POINT_EXTRA_5PCT",
                savedOrder.getDiscountSnapshots().get(1).getPolicyName());
        assertEquals(450,
                savedOrder.getDiscountSnapshots().get(1).getDiscountAmount());
    }
}
