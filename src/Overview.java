import Adapter.ExternalPriceAdapter;
import Adapter.ExternalPriceCalculator;
import models.Guitar;
import Strategies.*;
import Observer.PriceObserver;
import Observer.PriceSubject;

import Visitor.GuitarStore;
import Facade.GuitarStoreFacade;

public class Overview {
    public void OverviewApp() {

        // OBSERVER
        PriceSubject subject = new PriceSubject();
        PriceObserver priceObserver = new PriceObserver();
        subject.addObserver(priceObserver);

        //FACADE
        GuitarStoreFacade facade = new GuitarStoreFacade();

        Guitar guitar1 = facade.makeGuitar(subject, 2, 6, 2, new NoDiscount());

        System.out.println("Guitar #1:");
        System.out.println(guitar1);
        System.out.println("---------------------");

        Guitar guitar2 = facade.makeGuitar(subject, 1, 6, 2, new HolidayDiscount());

        System.out.println("Guitar #2:");
        System.out.println(guitar2);
        System.out.println("---------------------");

        Guitar guitar3 = facade.makeGuitar(subject, 3, 6, 2, new PromocodeDiscount());

        System.out.println("Guitar #3:");
        System.out.println(guitar3);
        System.out.println("---------------------");

        // ADAPTER
        Guitar guitar4 = facade.makeGuitar(subject, 4, 6, 2, new ExternalPriceAdapter(new ExternalPriceCalculator()));

        System.out.println("Guitar #4:");
        System.out.println(guitar4);
        System.out.println("----------------=-----");

        // VISITOR
        GuitarStore store = new GuitarStore();
        store.add(guitar1);
        store.add(guitar2);
        store.add(guitar3);
        store.add(guitar4);

        // FACA
        facade.performAnalytics();
        facade.showDiscountSummary();
    }
}
