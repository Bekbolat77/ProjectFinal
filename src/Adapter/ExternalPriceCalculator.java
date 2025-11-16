package Adapter;

public class ExternalPriceCalculator {

    public double calculatePrice(double cost) {
        double newCost = Math.round(cost * 0.8);
        int finalCost = (int) Math.round(cost * 0.8);
        return newCost;
    }
}
