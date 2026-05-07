package oop3.staticFinal;

public class Main {

    static void main() {
        Counter counter1 = new Counter();
        Counter counter2 = new Counter();

        Counter.incrementTotalCount();
        Counter.incrementTotalCount();

        counter1.incrementInstanceCount();
        counter1.incrementInstanceCount();

        counter2.incrementInstanceCount();

        System.out.println(counter1.toString());
        System.out.println(counter2.toString());

        System.out.println(Calculator.add(3, 5));
        System.out.println(Calculator.subtraction(3, 5));
        System.out.println(Calculator.multiplication(3, 5));
        System.out.println(Calculator.division(3, 5));
    }

}
