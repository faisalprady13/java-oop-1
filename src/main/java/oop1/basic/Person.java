package oop1.basic;

public class Person {
    private String name;
    private int age;
    private String gender;
    private Car car;


    public Person(String name, int age, String gender, Car car) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.car = car;
    }

    void introduce() {

        System.out.printf("\u001B[31mHello my name is %s, %d %s\n\u001B[0m", this.name, this.age, this.gender);
        System.out.printf("\u001B[31mI am a proud owner of the %s\n\u001B[0m", this.car.getDetails());
    }

}
