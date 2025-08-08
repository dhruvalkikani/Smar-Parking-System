package smartparking.com.main;

import smartparking.com.Models.Electric;
import smartparking.com.Models.FourWheeler;
import smartparking.com.Models.Vehicle;
import smartparking.com.service.SmartParkingSystem;

public class Main {
    public static void main(String[] args) {
        SmartParkingSystem system = new SmartParkingSystem(5);
        try {
            Vehicle v1 = new FourWheeler("Alice", "MH12AB1234", "9876543210");
            system.parkVehicle(v1);

            Vehicle v2 = new Electric("Bob", "MH14XY5678", "9123456789");
            system.parkVehicle(v2);

            system.viewAllVehicles();

            system.unparkVehicle("MH12AB1234");

            system.generateReports();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
