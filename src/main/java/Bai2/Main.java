package Bai2;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GoodsList inventory = new GoodsList(100);

        inventory.addGoods(new Food("F01", "Milk", 10, 20000,
                LocalDate.of(2025, 9, 1),
                LocalDate.of(2025, 10, 1), "Vinamilk"));

        inventory.addGoods(new Electronics("E01", "TV Samsung", 2, 12000000, 24, 0.2));
        inventory.addGoods(new Crockery("C01", "Ceramic Cup", 60, 30000, "Minh Long", LocalDate.of(2025, 9, 25)));

        int choice;
        do {
            System.out.println("===== SUPERMARKET INVENTORY MENU =====");
            System.out.println("1. Add Food item");
            System.out.println("2. Add Electronics item");
            System.out.println("3. Add Crockery item");
            System.out.println("4. Display all goods");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter product code: ");
                    String fCode = sc.nextLine();

                    System.out.print("Enter name: ");
                    String fName = sc.nextLine();

                    System.out.print("Enter quantity: ");
                    int fQty = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter unit price: ");
                    double fPrice = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter manufacturing date (yyyy-mm-dd): ");
                    LocalDate mfg = LocalDate.parse(sc.nextLine());

                    System.out.print("Enter expiration date (yyyy-mm-dd): ");
                    LocalDate exp = LocalDate.parse(sc.nextLine());

                    System.out.print("Enter supplier: ");
                    String supplier = sc.nextLine();

                    inventory.addGoods(new Food(fCode, fName, fQty, fPrice, mfg, exp, supplier));
                    break;

                case 2:
                    System.out.print("Enter product code: ");
                    String eCode = sc.nextLine();

                    System.out.print("Enter name: ");
                    String eName = sc.nextLine();

                    System.out.print("Enter quantity: ");
                    int eQty = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter unit price: ");
                    double ePrice = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter warranty months: ");
                    int warranty = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter power (KW): ");
                    double power = Double.parseDouble(sc.nextLine());

                    inventory.addGoods(new Electronics(eCode, eName, eQty, ePrice, warranty, power));
                    break;

                case 3:
                    System.out.print("Enter product code: ");
                    String cCode = sc.nextLine();

                    System.out.print("Enter name: ");
                    String cName = sc.nextLine();

                    System.out.print("Enter quantity: ");
                    int cQty = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter unit price: ");
                    double cPrice = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter manufacturer: ");
                    String manu = sc.nextLine();

                    System.out.print("Enter arrival date (yyyy-mm-dd): ");
                    LocalDate arrival = LocalDate.parse(sc.nextLine());

                    inventory.addGoods(new Crockery(cCode, cName, cQty, cPrice, manu, arrival));
                    break;

                case 4:
                    inventory.displayAll();
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
                    break;
            }
            System.out.println();

        } while (choice != 0);

        sc.close();
    }
}
