package StrategyPattern;

import DataModels.Order;

public class FixedDiscount implements DiscountStrategy {

    private double discountAmout;

    public FixedDiscount(double discountAmout){
        this.discountAmout = discountAmout;
    }


    @Override
    public double applyDiscount(Order order) {
        return Math.max(0, order.getTotalPrice()-discountAmout);
    }
    
}
