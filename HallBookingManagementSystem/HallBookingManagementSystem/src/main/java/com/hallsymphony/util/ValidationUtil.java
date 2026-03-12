package com.hallsymphony.util;

import java.util.regex.Pattern;

public class ValidationUtil {

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final String PHONE_REGEX = "^[0-9]{10,11}$";
    private static final String NAME_REGEX = "^[A-Za-z\\s]{2,50}$";
    private static final String ADDRESS_REGEX = "^[A-Za-z0-9\\s,.-]{5,100}$";

    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return Pattern.compile(EMAIL_REGEX).matcher(email).matches();
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    public static boolean isValidPhoneNumber(String phone) {
        if (phone == null || phone.isEmpty()) {
            return false;
        }
        return Pattern.compile(PHONE_REGEX).matcher(phone).matches();
    }

    public static boolean isValidName(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        return Pattern.compile(NAME_REGEX).matcher(name).matches();
    }

    public static boolean isValidAddress(String address) {
        if (address == null || address.isEmpty()) {
            return false;
        }
        return Pattern.compile(ADDRESS_REGEX).matcher(address).matches();
    }

    public static boolean validateDateRange(String startDate, String endDate) {
        if (startDate == null || endDate == null) {
            return false;
        }
        return startDate.compareTo(endDate) <= 0;
    }

    public static boolean validateTimeRange(String startTime, String endTime) {
        if (startTime == null || endTime == null) {
            return false;
        }
        return startTime.compareTo(endTime) < 0;
    }

    public static boolean isPositiveNumber(double value) {
        return value > 0;
    }

    public static boolean isPositiveInteger(int value) {
        return value > 0;
    }

    public static boolean isValidBookingDate(String bookingDate) {
        if (bookingDate == null || bookingDate.isEmpty()) {
            return false;
        }
        // Simple date format validation (yyyy-MM-dd)
        return bookingDate.matches("\\d{4}-\\d{2}-\\d{2}");
    }

    public static boolean isValidTime(String time) {
        if (time == null || time.isEmpty()) {
            return false;
        }
        // Simple time format validation (HH:mm)
        return time.matches("\\d{2}:\\d{2}");
    }

    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static String sanitizeInput(String input) {
        if (input == null) {
            return "";
        }
        // Remove any potential dangerous characters
        return input.trim().replaceAll("[<>\"'%;()&+]", "");
    }
}