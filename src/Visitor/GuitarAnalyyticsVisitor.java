package Visitor;
public class GuitarAnalyyticsVisitor implements Visitor {

    private int count = 0;
    private double totalPrice = 0;

    public void visit(models.Guitar guitar) {
        count++;
        totalPrice += guitar.getFinalCost();
    }

    public void printReport() {
        System.out.println("TOTAL GUITARS:" + count);
        System.out.println("TOTAL PRICR:" + totalPrice);
        System.out.println("AVERAGE PRICE:" + (totalPrice / count));
    }
}