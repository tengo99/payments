package com.example.payments.domain.discount;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DiscountConfig {

    @Bean
    public DiscountCalculator discountCalculator() {
        return new DiscountCalculator(List.of(
                new VipFixedDiscountPolicy(),
                new VvipRateDiscountPolicy()
        ));
    }
}
