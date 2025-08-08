package smartparking.com.Models;

import java.util.Objects;

public abstract class Vehicle {
    protected String ownerName;
    protected String vehicleNumber;
    protected String mobileNumber;

    public Vehicle(String ownerName, String vehicleNumber, String mobileNumber) {
        this.ownerName = ownerName;
        this.vehicleNumber = vehicleNumber;
        this.mobileNumber = mobileNumber;
    }

    public abstract double calculateFee(long durationInMinutes);

    public String getOwnerName() { return ownerName; }
    public String getVehicleNumber() { return vehicleNumber; }
    public String getMobileNumber() { return mobileNumber; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicle)) return false;
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(vehicleNumber, vehicle.vehicleNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleNumber);
    }

    @Override
    public String toString() {
        return vehicleNumber + " (" + this.getClass().getSimpleName() + ")";
    }
}