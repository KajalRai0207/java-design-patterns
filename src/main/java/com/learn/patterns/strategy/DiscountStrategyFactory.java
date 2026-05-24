package com.learn.patterns.strategy;

import java.util.HashMap;

public class DiscountStrategyFactory {
    public DiscountStrategy getStrategy(String membershipType){
        switch(membershipType) {
            case "gold":
                return new GoldDiscountStrategy();
            case "silver":
                return new SilverDiscountStrategy();
            case "pro":
                return new ProDiscountStrategy();
            default:
                return new NoDiscountStrategy();
        }

    }
}
