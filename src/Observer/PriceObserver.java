package Observer;

public class PriceObserver implements Observer {
    public void update(double oldPrice, double newPrice) {
        System.out.println("PRICE CHANGED:"+ oldPrice +" :"+ newPrice);
    }
}