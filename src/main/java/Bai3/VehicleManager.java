package Bai3;

import java.util.*;

public class VehicleManager {
    private List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        // Kiểm tra trùng số xe
        for (Vehicle existing : vehicles) {
            if (existing.getVehicleNumber().equalsIgnoreCase(v.getVehicleNumber())) {
                System.out.println("Vehicle number already exists!");
                return;
            }
        }
        vehicles.add(v);
        System.out.println("Vehicle added successfully!");
    }

    public void searchByVehicleNumber(String number) {
        for (Vehicle v : vehicles) {
            if (v.getVehicleNumber().equalsIgnoreCase(number)) {
                System.out.println(v);
                return;
            }
        }
        System.out.println("No vehicle found with number: " + number);
    }

    public void findByOwnerId(String id) {
        boolean found = false;
        for (Vehicle v : vehicles) {
            if (v.getOwner().getId().equals(id)) {
                System.out.println(v);
                found = true;
            }
        }
        if (!found) System.out.println("No vehicle found for owner ID: " + id);
    }

    public void deleteByManufacturer(String manu) {
        vehicles.removeIf(v -> v.getManufacturer().equalsIgnoreCase(manu));
        System.out.println("All vehicles from " + manu + " have been deleted!");
    }

    public void findMostVehiclesManufacturer() {
        if (vehicles.isEmpty()) {
            System.out.println("No data available!");
            return;
        }
        Map<String, Long> countMap = new HashMap<>();
        for (Vehicle v : vehicles) {
            countMap.put(v.getManufacturer(),
                    countMap.getOrDefault(v.getManufacturer(), 0L) + 1);
        }
        String maxManu = Collections.max(countMap.entrySet(), Map.Entry.comparingByValue()).getKey();
        System.out.println("Manufacturer with most vehicles: " + maxManu + " (" + countMap.get(maxManu) + ")");
    }

    public void sortByVehicleNumberDesc() {
        vehicles.sort((a, b) -> b.getVehicleNumber().compareToIgnoreCase(a.getVehicleNumber()));
        System.out.println("Sorted by vehicle number (desc)!");
    }

    public void countByType() {
        long cars = vehicles.stream().filter(v -> v instanceof Car).count();
        long motors = vehicles.stream().filter(v -> v instanceof Motorcycle).count();
        long trucks = vehicles.stream().filter(v -> v instanceof Truck).count();

        System.out.println("Statistics:");
        System.out.println(" Cars: " + cars);
        System.out.println(" Motorcycles: " + motors);
        System.out.println(" Trucks: " + trucks);
    }

    public void displayAll() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the system!");
            return;
        }
        System.out.println("\n=== VEHICLE LIST ===");
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }
}
