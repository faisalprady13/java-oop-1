package oop2.inheritance;

public class Main {

    static void main() {
        Vehicle vehicle = new Vehicle("subaru", "brz", "blue");
        Car car = new Car("BMW", "i8", "white", 2);
        Vehicle vehicle1 = new Car("BMW", "i8", "light blue", 4);
        Motorcycle motorcycle = new Motorcycle("Ducatti", "Diavel v4", "red", "sport");

        car.printDetails();
        vehicle1.printDetails();
        vehicle.printDetails();
        motorcycle.printDetails();
    }
}
