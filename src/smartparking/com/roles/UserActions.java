package smartparking.com.roles;

import smartparking.com.Models.ParkingDetails;
import smartparking.com.Models.Vehicle;

import java.util.List;

public interface UserActions {
    void parkVehicle(Vehicle v) throws Exception;
    void unparkVehicle(String vehicleNumber) throws Exception;
    List<ParkingDetails> viewParkingHistory(String vehicleNumber);
}

