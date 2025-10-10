package Bai3;

public abstract class Vehicle {
    protected String vehicleNumber;
    protected String manufacturer;
    protected int year;
    protected String color;
    protected Owner owner;

    public Vehicle(String vehicleNumber, String manufacturer, int year, String color, Owner owner) {
        this.vehicleNumber = vehicleNumber;
        this.manufacturer = manufacturer;
        this.year = year;
        this.color = color;
        this.owner = owner;
    }

    public String getVehicleNumber() { return vehicleNumber; }
    public String getManufacturer() { return manufacturer; }
    public Owner getOwner() { return owner; }

    public abstract String getType();

    @Override
    public String toString() {
        return String.format("[%s] Number=%s, Manufacturer=%s, Year=%d, Color=%s, %s",
                getType(), vehicleNumber, manufacturer, year, color, owner);
    }
}
