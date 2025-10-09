package Bai2;
import java.time.LocalDate;

public abstract class Goods {
    protected String productCode;
    protected String name;
    protected int quantity;
    protected double unitPrice;

    public Goods(String productCode, String name, int quantity, double unitPrice) {
        this.productCode = productCode;
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public abstract double getVAT();
    public abstract String evaluateConsumption();

    @Override
    public String toString() {
        return String.format("Code: %s | Name: %s | Qty: %d | Price: %.2f | VAT: %.2f%%",
                productCode, name, quantity, unitPrice, getVAT() * 100);
    }

    public String getProductCode() {
        return productCode;
    }
}
