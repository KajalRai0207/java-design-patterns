package com.learn.patterns.strategy;

public class SilverDiscountStrategy implements DiscountStrategy {
    @Override
    public BillSummary calculateDiscount(double orderAmount, double deliveryFee) {
        double discount = 0.1 * orderAmount;
        double finalAmount = orderAmount-discount+deliveryFee;
        BillSummary billSummary = new BillSummary(discount,deliveryFee,finalAmount);
        return billSummary;
    }
}
