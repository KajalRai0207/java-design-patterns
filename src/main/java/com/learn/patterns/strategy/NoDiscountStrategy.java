package com.learn.patterns.strategy;

public class NoDiscountStrategy implements DiscountStrategy{
    @Override
    public BillSummary calculateDiscount(double orderAmount, double deliveryFee) {
        BillSummary billSummary = new BillSummary(0,deliveryFee,orderAmount+deliveryFee);
        return billSummary;
    }
}
