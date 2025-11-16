package Visitor;
import java.util.ArrayList;
import java.util.List;
import models.Guitar;

public class GuitarStore {
      private final List<Guitar> list = new ArrayList<>();

    public void add(Guitar g) {
        list.add(g);
    }
       public void accept(Visitor visitor) {
        for (Guitar g : list) {
            g.accept(visitor);
        }
    }
}