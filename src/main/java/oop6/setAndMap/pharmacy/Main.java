package oop6.setAndMap.pharmacy;

public class Main {
    static void main() {
        Medication med1 = new Medication("light hp potion", true, 10);
        Medication med2 = new Medication("mana potion", true, 20);
        Medication med3 = new Medication("max hp potion", false, 99);

        Pharmacy pharmacyX = new Pharmacy();

        pharmacyX.save(med1);
        pharmacyX.save(med2);
        pharmacyX.save(med2);


        System.out.printf("\ncurrently we have %s medications:\n", pharmacyX.getCount());
        pharmacyX.printAll();

        pharmacyX.save(med3);

        System.out.printf("\ncurrently we have %s medications:\n", pharmacyX.getCount());
        pharmacyX.printAll();

        pharmacyX.delete("mana potion");


        System.out.printf("\ncurrently we have %s medications:\n", pharmacyX.getCount());
        pharmacyX.printAll();
    }
}
