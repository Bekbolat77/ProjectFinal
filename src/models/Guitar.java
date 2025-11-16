package models;

import Visitor.Visitor;
import Strategies.*;
public class Guitar {


    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
    public double getFinalCost() {
        return FinalCost;
    }



    private Observer.Subject subject;

    //mat of guitar
    private final double CoefficientOfWork=1.8;
    private final String Material; //type of wood
    private final int MaterialCost;

    // strings for guitar
    private final int StringNumbers; //5,6,7
    private final int CostPerString; //придумай хз
    private final String typeOfString; //Nylon, chrome, bronze, nickel, stainless steel
    private final double TotalCost;

    public double getTotalCost() {
        return TotalCost;
    }
    private final DiscountStrategyInterface discountObject;
    private final double FinalCost;


    private Guitar(Guitar_builder builder) {
        this.Material=builder.Material;
        this.MaterialCost=builder.MaterialCost;
        this.StringNumbers=builder.StringNumbers;
        this.CostPerString=builder.CostPerString;
        this.typeOfString=builder.typeOfString;
        this.TotalCost=CalculateTotalCost();
        //strategy//
        this.discountObject= builder.discountObject;
        this.FinalCost = discountObject.applyDiscount(TotalCost);


        this.subject = builder.subject;
        //observer
        if (subject != null) {
            subject.notifyObservers(TotalCost, FinalCost);
        }
    }

    public static class Guitar_builder {
        //mat of guitar
        private String Material;
        private int MaterialCost;

        // strings for guitar
        private int StringNumbers;
        private int CostPerString;
        private String typeOfString;

       // obserbver
        private Observer.Subject subject;
        public Guitar_builder setSubject(Observer.Subject subject) {
            this.subject = subject;
            return this;
        }


        //Discounts for buying
        private DiscountStrategyInterface discountObject= new NoDiscount();

        public Guitar_builder setDiscount(DiscountStrategyInterface discountObject) {
            this.discountObject = discountObject;
            return this;
        }
        public Guitar_builder setMaterial(int choice1) {
            switch (choice1){
                case 1:
                    this.Material= "mahogany";
                    this.MaterialCost=600;
                    break;
                case 2:
                    this.Material= "spruce";
                    this.MaterialCost=520;
                    break;
                case 3:
                    this.Material= "maple";
                    this.MaterialCost=420;
                    break;
                case 4:
                    this.Material= "alder";
                    this.MaterialCost=320;
                    break;
                case 5:
                    this.Material= "ash";
                    this.MaterialCost=580;
                    break;
        }
        return this;
        }
        public Guitar_builder setString(int choice) {
            switch (choice) {
                case 1:
                    this.typeOfString= "nylon";
                    this.CostPerString=30;
                    break;
                case 2:
                    this.typeOfString= "bronze";
                    this.CostPerString=40;
                    break;
                case 3:this.typeOfString= "nickel";
                    this.CostPerString=50;
                    break;
                case 4:
                    this.typeOfString= "stainless steel";
                    this.CostPerString=45;
                    break;
                case 5:
                    this.typeOfString= "chrome";
                    this.CostPerString=67;
                    break;
            }
        return this;
        }
//        public Guitar_builder setMaterial(String Material) {
//            this.Material = Material;
//            MaterialCost=400;
//            return this;
//        }

        public Guitar_builder setStringNumbers(int stringNumbers) {
            this.StringNumbers = stringNumbers;
            return this;
        }

        public Guitar build() {
            return new Guitar(this);
        }
    }
    public double CalculateTotalCost() {
        return this.StringNumbers*this.CostPerString*CoefficientOfWork + this.MaterialCost*CoefficientOfWork;
    }
    @Override
    public String toString() {//чтоб красиво было
        return "Your models.Guitar Characteristics:\n " +
                " Material = " + Material + ",\n" +
                " Type of Strings = " + typeOfString + ",\n" +
                " Strings = " + StringNumbers + ",\n" +
                " Cost per string = " + CostPerString + ",\n" +
                " Total Cost = " + TotalCost + ",\n" +
                " CoefficientOfWork = " + CoefficientOfWork + ",\n" +
                " Final Cost = " + FinalCost;
    }
}

