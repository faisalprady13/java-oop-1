package oop2.inheritance;

public class Car extends Vehicle {
    private int doorAmount;


    public Car(String brand, String model, String color, int doorAmount) {
        super(brand, model, color);
        this.doorAmount = doorAmount;
    }

    @Override
    void printDetails() {
        System.out.printf("the %s %s %s has %d doors!!\n", this.color, this.brand, this.model, this.doorAmount);
    }
}
