package com.learn.patterns.strategy;

public interface DiscountStrategy {

    public BillSummary calculateDiscount(double orderAmount, double deliveryFee );
}
