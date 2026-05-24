package com.learn.patterns.strategy;

public class ProDiscountStrategy implements DiscountStrategy{
    @Override
    public BillSummary calculateDiscount(double orderAmount, double deliveryFee) {
        double discount = 0.3 * orderAmount;
        double finalAmount = orderAmount-discount;
        BillSummary billSummary = new BillSummary(discount,deliveryFee,finalAmount);
        return billSummary;
    }
}
