package smartparking.com.Models;

public class Electric extends Vehicle {
    public Electric(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public double calculateFee(long durationInMinutes) {
        // Example: discounted fee, ₹15 per hour
        return Math.ceil(durationInMinutes / 60.0) * 15;
    }
}