package oop2.inheritance;

public class Motorcycle {
    String type;
    Vehicle vehicle;


    public Motorcycle(String brand, String model, String color, String type) {
        this.vehicle = new Vehicle(brand, model, color);
        this.type = type;
    }

    public void printDetails() {
        System.out.printf("This %s %s %s is a %s type motorcycle\n", this.vehicle.color, this.vehicle.brand, this.vehicle.model, this.type);
    }
}
