package Bai2;

import java.time.LocalDate;

public class Food extends Goods {
    private LocalDate manufacturingDate;
    private LocalDate expirationDate;
    private String supplier;

    public Food(String code, String name, int qty, double price,
                LocalDate mfg, LocalDate exp, String supplier) {
        super(code, name, qty, price);
        this.manufacturingDate = mfg;
        this.expirationDate = exp;
        this.supplier = supplier;
    }

    @Override
    public double getVAT() {
        return 0.05;
    }

    @Override
    public String evaluateConsumption() {
        if (quantity > 0 && expirationDate.isBefore(LocalDate.now()))
            return "Hard to sell";
        return "Normal";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | MFG: %s | EXP: %s | Supplier: %s | Status: %s",
                manufacturingDate, expirationDate, supplier, evaluateConsumption());
    }
}
