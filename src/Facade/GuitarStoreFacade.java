package Facade;

import models.Guitar;
import Observer.Subject;
import Strategies.DiscountStrategyInterface;
import Visitor.GuitarStore;
import Visitor.GuitarAnalyyticsVisitor;
import Visitor.DiscountSummaryVisitor;

public class GuitarStoreFacade {

    private GuitarStore store = new GuitarStore();


    public Guitar makeGuitar(
            Subject subject,
            int materialType,
            int stringCount,
            int stringType,
            DiscountStrategyInterface discount
    ) {

        Guitar guitar = new Guitar.Guitar_builder()
                .setSubject(subject)
                .setMaterial(materialType)
                .setStringNumbers(stringCount)
                .setString(stringType)
                .setDiscount(discount)
                .build();

        store.add(guitar);

        return guitar;
    }


    public void performAnalytics() {
        GuitarAnalyyticsVisitor analyticsVisitor = new GuitarAnalyyticsVisitor();
        store.accept(analyticsVisitor);
        analyticsVisitor.printReport();
    }


    public void showDiscountSummary() {
        DiscountSummaryVisitor discountVisitor = new DiscountSummaryVisitor();
        store.accept(discountVisitor);
        discountVisitor.printSummary();
    }
}
