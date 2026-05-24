package com.learn.patterns.strategy;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Customer {
    private String name;
    private String membershipType;
    private double orderAmount;
    private double deliveryFee;
}
