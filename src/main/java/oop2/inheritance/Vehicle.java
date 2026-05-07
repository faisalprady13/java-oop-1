package oop2.inheritance;

public class Vehicle {
    String brand;
    String model;
    String color;


    public Vehicle(String brand, String model, String color) {
        this.brand = brand;
        this.model = model;
        this.color = color;
    }

    void printDetails() {
        System.out.printf("it a %s %s %s !!\n", this.color, this.brand, this.model);
    }

}
