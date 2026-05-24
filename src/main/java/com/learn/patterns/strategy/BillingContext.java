package com.learn.patterns.strategy;

public class BillingContext {
    DiscountStrategy strategy;

    public BillingContext(DiscountStrategy strategy){
        this.strategy=strategy;
    }

    public void generateBill(Customer customer){
        BillSummary billSummary = this.strategy.calculateDiscount(customer.getOrderAmount(),customer.getDeliveryFee());
        System.out.println("Order Summary : "+customer.getName());
        System.out.println("Order Amount : "+customer.getOrderAmount());
        System.out.println("Discount applied : "+billSummary.getDiscount());
        System.out.println("Delivery fee (free or not) : "+customer.getDeliveryFee());
        System.out.println("Final total : "+billSummary.getFinalAmount());
    }
}
