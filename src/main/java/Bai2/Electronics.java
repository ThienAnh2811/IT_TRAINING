package Bai2;
public class Electronics extends Goods {
    private int warrantyMonths;
    private double powerKW;

    public Electronics(String code, String name, int qty, double price,
                       int warrantyMonths, double powerKW) {
        super(code, name, qty, price);
        this.warrantyMonths = warrantyMonths;
        this.powerKW = powerKW;
    }

    @Override
    public double getVAT() {
        return 0.10;
    }

    @Override
    public String evaluateConsumption() {
        if (quantity < 3)
            return "Fast selling";
        return "Normal";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | Warranty: %d months | Power: %.2fKW | Status: %s",
                warrantyMonths, powerKW, evaluateConsumption());
    }
}
