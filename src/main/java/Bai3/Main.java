package Bai3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VehicleManager manager = new VehicleManager();

        while (true) {
            System.out.println("\n==== VEHICLE MANAGEMENT MENU ====");
            System.out.println("1. Add vehicle");
            System.out.println("2. Search by vehicle number");
            System.out.println("3. Find by owner ID");
            System.out.println("4. Delete all by manufacturer");
            System.out.println("5. Find manufacturer with most vehicles");
            System.out.println("6. Sort vehicles by number (desc)");
            System.out.println("7. Statistics by type");
            System.out.println("8. Display all");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter type (car/motor/truck): ");
                    String type = sc.nextLine().toLowerCase();

                    System.out.print("Vehicle number (5 chars): ");
                    String number = sc.nextLine();

                    System.out.print("Manufacturer: ");
                    String manufacturer = sc.nextLine();

                    System.out.print("Year of manufacture: ");
                    int year = Integer.parseInt(sc.nextLine());

                    System.out.print("Color: ");
                    String color = sc.nextLine();

                    System.out.print("Owner ID (12 digits): ");
                    String id = sc.nextLine();

                    System.out.print("Owner full name: ");
                    String name = sc.nextLine();

                    System.out.print("Owner email: ");
                    String email = sc.nextLine();

                    Owner owner = new Owner(id, name, email);

                    switch (type) {
                        case "car" -> {
                            System.out.print("Number of seats: ");
                            int seats = Integer.parseInt(sc.nextLine());
                            System.out.print("Engine type: ");
                            String engine = sc.nextLine();
                            manager.addVehicle(new Car(number, manufacturer, year, color, owner, seats, engine));
                        }
                        case "motor" -> {
                            System.out.print("Capacity (cc): ");
                            double cc = Double.parseDouble(sc.nextLine());
                            manager.addVehicle(new Motorcycle(number, manufacturer, year, color, owner, cc));
                        }
                        case "truck" -> {
                            System.out.print("Tonnage: ");
                            double ton = Double.parseDouble(sc.nextLine());
                            manager.addVehicle(new Truck(number, manufacturer, year, color, owner, ton));
                        }
                        default -> System.out.println("Invalid type!");
                    }
                }
                case 2 -> {
                    System.out.print("Enter vehicle number: ");
                    manager.searchByVehicleNumber(sc.nextLine());
                }
                case 3 -> {
                    System.out.print("Enter owner ID: ");
                    manager.findByOwnerId(sc.nextLine());
                }
                case 4 -> {
                    System.out.print("Enter manufacturer: ");
                    manager.deleteByManufacturer(sc.nextLine());
                }
                case 5 -> manager.findMostVehiclesManufacturer();
                case 6 -> manager.sortByVehicleNumberDesc();
                case 7 -> manager.countByType();
                case 8 -> manager.displayAll();
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
