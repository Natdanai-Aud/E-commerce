package StrategyPattern;
import DataModels.Order;
/**
 * โดยลดราคาตามเปอร์เซ็นต์ที่กำหนดใน constructor (เช่น 10%)
 */
public class PercentageDiscount implements DiscountStrategy{
    private final double percentage;

    public PercentageDiscount(double percentage){
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice() * (1.0 - percentage / 100.0);
    }
    
}
