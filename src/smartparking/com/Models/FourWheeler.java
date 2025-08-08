package smartparking.com.Models;

public class FourWheeler extends Vehicle {
    public FourWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public double calculateFee(long durationInMinutes) {
        // Example: ₹20 per hour
        return Math.ceil(durationInMinutes / 60.0) * 20;
    }
}