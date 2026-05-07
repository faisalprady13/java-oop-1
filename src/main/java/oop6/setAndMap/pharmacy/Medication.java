package oop6.setAndMap.pharmacy;

public class Medication {
    private String name;
    private boolean availability;
    private int price;

    public Medication(String name, boolean availability, int price) {
        this.name = name;
        this.availability = availability;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("the %s costs %d gold. status: %s\n", this.name, this.price, this.availability ?
                "available" :
                "unavailable");
    }
}
