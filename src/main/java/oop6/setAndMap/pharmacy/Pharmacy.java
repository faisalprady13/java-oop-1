package oop6.setAndMap.pharmacy;

import java.util.HashMap;
import java.util.Map;

public class Pharmacy {
    private Map<String, Medication> medications = new HashMap<>();

    public int getCount() {
        return medications.size();
    }

    public void save(Medication medication) {
        Medication result = medications.put(medication.getName(), medication);
        if (result == null) {
            System.out.println(medication.getName() + " is successfully stored");
        } else {
            System.out.println(medication.getName() + " is already stored");
        }
    }

    public Medication find(String name) {
        return medications.get(name);
    }

    public void delete(String name) {
        Medication result = medications.remove(name);
        if (result != null) {
            System.out.println(name + " is successfully removed");
        } else {
            System.out.println(name + " is already removed");
        }
    }

    public void printAll() {
        medications.values().forEach(System.out::print);
    }
}

