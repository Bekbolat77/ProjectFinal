package Visitor;
import models.Guitar;
public class DiscountSummaryVisitor implements Visitor {



    private double totalFullPrice = 0;     // полный цена
    private double totalFinalPrice = 0;    // со скидкой
    private double totalSaved = 0;         // сэкономленнеый

    @Override
    public void visit(Guitar guitar) {

        double full = guitar.getTotalCost();      // без
        double finalCost = guitar.getFinalCost(); // со
        double saved = full - finalCost;

        if (saved < 0) saved = 0;



        totalFullPrice += full;
        totalFinalPrice += finalCost;
        totalSaved += saved;


        System.out.println("--------------------------------");

        System.out.println("GUITAR:");

        System.out.println("Full price (withouyt): " + full);

        System.out.println("Final price (discounted): " + finalCost);

        System.out.println("Saved: " + saved);
    }

    public void printSummary() {
        System.out.println("---------------------");

        System.out.println("FINAL DISCOUNT SUMMARY");

        System.out.println("Total full pric (withouyt discount): " + totalFullPrice);

        System.out.println("Total price with discount:      " + totalFinalPrice);

        System.out.println("TOTAL SAVD:                    " + totalSaved);



        System.out.println("---------------------");
    }
}