package com.learn.patterns.strategy;

import java.util.ArrayList;
import java.util.List;

public class StrategyPatternDemo {

    public static void main(String[] args){
        List<Customer> customers = new ArrayList<>();
        Customer c1 = new Customer("Ravi", "none",400,50);
        Customer c2 = new Customer("Priya", "silver",800,50);
        Customer c3 = new Customer("Arjun", "gold",1200,50);
        Customer c4 = new Customer("Sneha", "pro",2000,50);

        customers.add(c1);
        customers.add(c2);
        customers.add(c3);
        customers.add(c4);

        DiscountStrategyFactory strategyFactory = new DiscountStrategyFactory();
        for(Customer c : customers){
            DiscountStrategy strategy = strategyFactory.getStrategy(c.getMembershipType());
            BillingContext billingContext = new BillingContext(strategy);
            billingContext.generateBill(c);
        }


    }


}
