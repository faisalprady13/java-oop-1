package oop1.basic;

public class Car {
    private String brand;
    private String model;
    private String color;
    private int year;
    private int speed;
    private int limit;
    private boolean started;

    public void setStarted(boolean started) {
        this.started = started;
    }

    public Car(String brand, String model, String color, int year, int limit) {
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.speed = 0;
        this.year = year;
        this.limit = limit;
    }

    public String getDetails() {
        return String.format("%d %s %s %s", this.year, this.color, this.brand, this.model);
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    void starts() {
        if (!this.started) {
            setStarted(true);
            System.out.printf("The %s started!\n", this.getDetails());
        } else {
            System.out.printf("The %s has already started!\n", this.getDetails());
        }
    }

    void accelerates() {
        if (this.started) {
            if (this.speed < this.limit) {
                setSpeed(this.speed + 100);
                System.out.printf("accelerated to %d\n", this.speed);
            } else {
                System.out.printf("cant accelerated, at speed limit of %d\n", this.speed);
            }
        } else {
            System.out.println("Car is not started yet");
        }
    }
}
