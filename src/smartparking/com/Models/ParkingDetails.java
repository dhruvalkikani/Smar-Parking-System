package smartparking.com.Models;

import java.time.LocalDateTime;

public class ParkingDetails {
    private Vehicle vehicle;
    private String slotId;
    private LocalDateTime entryTime;

    public ParkingDetails(Vehicle vehicle, String slotId, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.slotId = slotId;
        this.entryTime = entryTime;
    }

    public Vehicle getVehicle() { return vehicle; }
    public String getSlotId() { return slotId; }
    public LocalDateTime getEntryTime() { return entryTime; }
}
