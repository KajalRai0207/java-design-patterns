package com.learn.patterns.strategy;

public class GoldDiscountStrategy implements DiscountStrategy{

    @Override
    public BillSummary calculateDiscount(double orderAmount, double deliveryFee) {
        double discount = 0.2 * orderAmount;
        double finalAmount = orderAmount-discount;
        BillSummary billSummary = new BillSummary(discount,deliveryFee,finalAmount);
        return billSummary;
    }
}
