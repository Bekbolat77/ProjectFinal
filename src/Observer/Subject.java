package Observer;
public interface Subject {

      void addObserver(Observer obs);
      void removeObserver(Observer obs);
      void notifyObservers(double oldPrice, double newPrice);
}
