package oop1.basic;

public class Main {

    static void main() {
        Car car1 = new Car("Nissan", "370z", "purple", 2026, 200);
        car1.accelerates();
        car1.starts();
        car1.accelerates();
        car1.accelerates();
        car1.accelerates();

        Person person2 = new Person("Jane", 25, "Female", car1);
        person2.introduce();

        Car car2 = new Car("Toyota", "GT86", "red", 2025, 300);
        car2.starts();
        car2.accelerates();
        car2.accelerates();
        car2.accelerates();
        car2.accelerates();

        Person person1 = new Person("Faisal", 30, "Male", car2);
        person1.introduce();

    }
}
