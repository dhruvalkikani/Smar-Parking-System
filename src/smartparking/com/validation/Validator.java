package smartparking.com.validation;

import smartparking.com.exception.InvalidMobileNumberException;
import smartparking.com.exception.InvalidVehicleNumberException;

import java.util.regex.Pattern;

public class Validator {
    private static final Pattern ownerNamePattern = Pattern.compile("^[A-Za-z ]+$");
    private static final Pattern vehicleNumberPattern = Pattern.compile("^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$");
    private static final Pattern mobileNumberPattern = Pattern.compile("^\\d{10}$");

    public static void validateOwnerName(String name) throws IllegalArgumentException {
        if (!ownerNamePattern.matcher(name).matches()) {
            throw new IllegalArgumentException("Invalid owner name. Alphabets and spaces only.");
        }
    }

    public static void validateVehicleNumber(String vnum) throws InvalidVehicleNumberException {
        if (!vehicleNumberPattern.matcher(vnum).matches()) {
            throw new InvalidVehicleNumberException("Invalid vehicle number format.");
        }
    }

    public static void validateMobileNumber(String mobile) throws InvalidMobileNumberException {
        if (!mobileNumberPattern.matcher(mobile).matches()) {
            throw new InvalidMobileNumberException("Invalid mobile number format.");
        }
    }
}
