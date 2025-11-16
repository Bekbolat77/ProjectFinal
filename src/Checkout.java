
import Facade.GuitarStoreFacade;
import models.Guitar;
import Strategies.*;
import Observer.PriceObserver;
import Observer.PriceSubject;
import java.util.Scanner;
public class Checkout {
    public void zapros(){
        Scanner input = new Scanner(System.in);
        PriceSubject subject = new PriceSubject();
        PriceObserver priceObserver = new PriceObserver();
        subject.addObserver(priceObserver);

        //FACAD
        GuitarStoreFacade facade = new GuitarStoreFacade();
        System.out.println("Select material: \n " +
                            "1= mahogany \n" +
                            "2= spruce \n" +
                            "3= maple \n" +
                            "4= alder \n" +
                            "5= ash. \n");
        int GuitarMaterialChoice = input.nextInt();

        System.out.println("Select number of strings: \n " +
                "5,6 или 7");
        int StringNum = input.nextInt();
        System.out.println("Select string type: \n " +
                "1= nylon(30$) \n" +
                "2= bronze(40$) \n" +
                "3= nickel(50$) \n" +
                "4= stainless steel(45$) \n" +
                "5= chrome(67$). \n");
        int StringType = input.nextInt();
        System.out.println("Select the type of Discount: \n " +
                "1= NoDiscount \n" +
                "2= Holiday \n" +
                "3= Promocode \n");
        int SelectDiscount = input.nextInt();
        DiscountStrategyInterface discount;
        if (SelectDiscount == 1) {
            discount = new NoDiscount();
        } else if (SelectDiscount == 2) {
            discount = new HolidayDiscount();
        } else if (SelectDiscount == 3) {
            discount = new PromocodeDiscount();
        } else {
            discount = new NoDiscount();
        }
        Guitar guitar1 = facade.makeGuitar(subject, GuitarMaterialChoice, StringNum, StringType, discount);

        System.out.println("Here is your Guitar:");
        System.out.println(guitar1);
        System.out.println("--------------------=-");
        facade.performAnalytics();
        facade.showDiscountSummary();
    }
}
