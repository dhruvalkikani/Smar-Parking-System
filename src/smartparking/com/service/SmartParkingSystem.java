package smartparking.com.service;

import smartparking.com.exception.FullParkingLotException;
import smartparking.com.exception.InvalidExitException;
import smartparking.com.Models.Electric;
import smartparking.com.Models.ParkingDetails;
import smartparking.com.Models.TwoWheeler;
import smartparking.com.Models.Vehicle;
import smartparking.com.roles.AdminActions;
import smartparking.com.roles.UserActions;
import smartparking.com.validation.Validator;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class SmartParkingSystem implements UserActions, AdminActions {

    private final int maxSlots;
    private Queue<String> availableSlots;
    private Map<String, ParkingDetails> parkedVehicles;  // vehicleNumber -> smartparking.com.Models.ParkingDetails
    private Set<String> currentVehiclesSet;  // to avoid duplicates
    private Map<String, List<ParkingDetails>> parkingHistory; // vehicleNumber -> list of parking records

    public SmartParkingSystem(int totalSlots) {
        this.maxSlots = totalSlots;
        this.availableSlots = new LinkedList<>();
        for (int i = 1; i <= totalSlots; i++) {
            availableSlots.offer("P" + i);
        }
        this.parkedVehicles = new HashMap<>();
        this.currentVehiclesSet = new HashSet<>();
        this.parkingHistory = new HashMap<>();
    }

    @Override
    public void parkVehicle(Vehicle vehicle) throws Exception {
        String vnum = vehicle.getVehicleNumber();
        if (currentVehiclesSet.contains(vnum)) {
            throw new IllegalArgumentException("smartparking.com.Models.Vehicle already parked.");
        }
        if (availableSlots.isEmpty()) {
            throw new FullParkingLotException("Parking lot is full.");
        }

        Validator.validateOwnerName(vehicle.getOwnerName());
        Validator.validateVehicleNumber(vehicle.getVehicleNumber());
        Validator.validateMobileNumber(vehicle.getMobileNumber());

        String slot = availableSlots.poll();
        LocalDateTime entryTime = LocalDateTime.now();
        ParkingDetails pd = new ParkingDetails(vehicle, slot, entryTime);
        parkedVehicles.put(vnum, pd);
        currentVehiclesSet.add(vnum);

        // Update history
        parkingHistory.putIfAbsent(vnum, new ArrayList<>());
        parkingHistory.get(vnum).add(pd);

        System.out.printf("smartparking.com.Models.Vehicle added: %s | Slot: %s | Entry Time: %s\n",
                vnum, slot, entryTime.toString());
    }

    @Override
    public void unparkVehicle(String vehicleNumber) throws Exception {
        if (!parkedVehicles.containsKey(vehicleNumber)) {
            throw new InvalidExitException("smartparking.com.Models.Vehicle not found in parking.");
        }

        ParkingDetails pd = parkedVehicles.get(vehicleNumber);
        LocalDateTime exitTime = LocalDateTime.now();
        Duration duration = Duration.between(pd.getEntryTime(), exitTime);
        long minutes = duration.toMinutes();

        double fee = pd.getVehicle().calculateFee(minutes);
        parkedVehicles.remove(vehicleNumber);
        currentVehiclesSet.remove(vehicleNumber);
        availableSlots.offer(pd.getSlotId());

        long hoursPart = minutes / 60;
        long minsPart = minutes % 60;

        System.out.printf("smartparking.com.Models.Vehicle exited: %s | Duration: %d hour(s) %d mins | Fee: ₹%.2f\n",
                vehicleNumber, hoursPart, minsPart, fee);
    }

    @Override
    public List<ParkingDetails> viewParkingHistory(String vehicleNumber) {
        return parkingHistory.getOrDefault(vehicleNumber, Collections.emptyList());
    }

    @Override
    public void viewAllVehicles() {
        if (parkedVehicles.isEmpty()) {
            System.out.println("No vehicles currently parked.");
            return;
        }
        System.out.println("Vehicles currently parked:");
        int index = 1;
        for (ParkingDetails pd : parkedVehicles.values()) {
            LocalDateTime entryTime = pd.getEntryTime();
            String formattedTime = entryTime.getHour() + ":" + String.format("%02d", entryTime.getMinute());
            System.out.printf("%d. %s - Since: %s\n", index++, pd.getVehicle().toString(), formattedTime);
        }
    }

    @Override
    public void generateReports() {
        System.out.println("[Admin Report]");
        long totalVehicles = parkedVehicles.size();
        long electricCount = parkedVehicles.values().stream()
                .filter(pd -> pd.getVehicle() instanceof Electric)
                .count();

        // 2-wheelers parked for more than 3 hours (180 minutes)
        long twoWheelersLongPark = parkedVehicles.values().stream()
                .filter(pd -> pd.getVehicle() instanceof TwoWheeler)
                .filter(pd -> Duration.between(pd.getEntryTime(), LocalDateTime.now()).toMinutes() > 180)
                .count();

        // Count per vehicle type
        Map<String, Long> vehicleTypeCounts = parkedVehicles.values().stream()
                .collect(Collectors.groupingBy(pd -> pd.getVehicle().getClass().getSimpleName(), Collectors.counting()));

        System.out.println("- Total Vehicles Parked: " + totalVehicles);
        System.out.println("- smartparking.com.Models.Electric Vehicles: " + electricCount);
        System.out.println("- 2-Wheelers > 3 hours: " + twoWheelersLongPark);
        System.out.println("- Count per smartparking.com.Models.Vehicle Type:");
        vehicleTypeCounts.forEach((type, count) -> System.out.println("  " + type + ": " + count));
    }
}
