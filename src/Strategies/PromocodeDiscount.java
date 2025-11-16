package Strategies;
import java.util.Scanner;
public class PromocodeDiscount implements DiscountStrategyInterface {
    @Override
    public double applyDiscount(double totalCost) {
        Scanner input = new Scanner(System.in);
        System.out.print("Do you have promocode?: ");
        String existence = input.nextLine().toLowerCase();
        if  (existence.equals("yes")) {
            System.out.print("Vvedite promocode: ");
            String promocode = input.nextLine().toLowerCase();
            if (promocode.equals("banzai")){
                System.out.println("-30% discount is active.");
                return totalCost * 0.7;
            }
            else{
                System.out.println("Discount was not activated.");
                return (totalCost);
            }
        }
        return totalCost;
    }
}