package Observer;
import java.util.ArrayList;
import java.util.List;

public class PriceSubject implements Subject {
    private final List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer obs) {
        observers.add(obs);
    }

       public void removeObserver(Observer obs) {
        observers.remove(obs);
    }

    public void notifyObservers(double oldPrice, double newPrice) {
        for (Observer obs : observers) {
            obs.update(oldPrice, newPrice);
        }
    }
}