package com.learn.patterns.strategy;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class BillSummary {
    private double discount;
    private double deliveryFee;
    private double finalAmount;
}
