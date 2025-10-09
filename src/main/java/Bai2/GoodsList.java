package Bai2;

import java.util.Scanner;

public class GoodsList {
    private Goods[] list;
    private int count;

    public GoodsList(int size) {
        list = new Goods[size];
        count = 0;
    }

    public boolean isDuplicate(String code) {
        for (int i = 0; i < count; i++) {
            if (list[i].getProductCode().equalsIgnoreCase(code)) {
                return true;
            }
        }
        return false;
    }

    public void addGoods(Goods g) {
        if (!isDuplicate(g.getProductCode()) && count < list.length) {
            list[count++] = g;
            System.out.println("Added successfully!");
        } else {
            System.out.println("Duplicate product code or list full!");
        }
    }

    public void displayAll() {
        System.out.println("=== INVENTORY LIST ===");
        for (int i = 0; i < count; i++) {
            System.out.println(list[i]);
        }
    }
}
