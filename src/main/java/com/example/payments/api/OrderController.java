package com.example.payments.api;

import com.example.payments.api.dto.PayOrderRequest;
import com.example.payments.api.dto.PayOrderResponse;
import com.example.payments.domain.order.Order;
import com.example.payments.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/pay")
    public PayOrderResponse pay(@RequestBody @Valid PayOrderRequest req) {
        Order order = orderService.pay(
                req.getMemberId(),
                req.getProductName(),
                req.getOriginalPrice(),
                req.getPaymentMethod()
        );
        return PayOrderResponse.from(order);
    }
}
