package Adapter;
import Strategies.DiscountStrategyInterface;

public class ExternalPriceAdapter implements DiscountStrategyInterface {

    private ExternalPriceCalculator calculator;

    public ExternalPriceAdapter(ExternalPriceCalculator calculator) {
        this.calculator = calculator;
    }
    @Override
    public double applyDiscount(double totalCost) {
        return calculator.calculatePrice(totalCost);
    }
}
