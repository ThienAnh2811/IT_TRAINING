package Bai3;

public class Motorcycle extends Vehicle {
    private double capacity;

    public Motorcycle(String vehicleNumber, String manufacturer, int year, String color,
                      Owner owner, double capacity) {
        super(vehicleNumber, manufacturer, year, color, owner);
        this.capacity = capacity;
    }

    @Override
    public String getType() {
        return "Motorcycle";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", Capacity=%.1fcc", capacity);
    }
}
