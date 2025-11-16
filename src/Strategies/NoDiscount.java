package Strategies;
public class NoDiscount implements DiscountStrategyInterface {
    @Override
    public double applyDiscount(double totalCost) {
        return totalCost;
    }
}
