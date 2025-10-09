package Bai2;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Crockery extends Goods {
    private String manufacturer;
    private LocalDate arrivalDate;

    public Crockery(String code, String name, int qty, double price,
                    String manufacturer, LocalDate arrivalDate) {
        super(code, name, qty, price);
        this.manufacturer = manufacturer;
        this.arrivalDate = arrivalDate;
    }

    @Override
    public double getVAT() {
        return 0.10;
    }

    @Override
    public String evaluateConsumption() {
        long daysStored = ChronoUnit.DAYS.between(arrivalDate, LocalDate.now());
        if (quantity > 50 && daysStored > 10)
            return "Slow selling";
        return "Normal";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | Manufacturer: %s | Arrival: %s | Status: %s",
                manufacturer, arrivalDate, evaluateConsumption());
    }
}
