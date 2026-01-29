package com.example.payments.domain.discount;

import lombok.Value;

import java.util.List;

@Value
public class DiscountResult {
    long finalPrice;
    List<DiscountLine> lines;
}
