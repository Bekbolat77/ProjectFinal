package Strategies;
public class HolidayDiscount implements DiscountStrategyInterface {
    @Override
    public double applyDiscount(double totalCost) {
        return totalCost * 0.85;
    }
}
