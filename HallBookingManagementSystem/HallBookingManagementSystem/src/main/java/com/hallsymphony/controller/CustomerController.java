package com.hallsymphony.controller;

import com.hallsymphony.model.booking.Booking;
import com.hallsymphony.model.hall.Hall;
import com.hallsymphony.model.issue.Issue;
import com.hallsymphony.model.payment.Payment;
import com.hallsymphony.model.payment.Receipt;
import com.hallsymphony.model.user.Customer;
import com.hallsymphony.model.user.User;
import com.hallsymphony.service.*;
import com.hallsymphony.exception.BookingNotAllowedException;
import com.hallsymphony.exception.PaymentFailedException;
import com.hallsymphony.util.ValidationUtil;

import java.util.List;

public class CustomerController {

    private UserService userService;
    private HallService hallService;
    private BookingService bookingService;
    private PaymentService paymentService;
    private IssueService issueService;

    public CustomerController() {
        this.userService = new UserService();
        this.hallService = new HallService();
        this.bookingService = new BookingService();
        this.paymentService = new PaymentService();
        this.issueService = new IssueService();
    }

    // Registration method
    public boolean registerCustomer(String fullName, String email, String password,
                                    String phoneNumber, String address) {
        // Validate inputs
        if (!ValidationUtil.isValidName(fullName)) {
            return false;
        }

        if (!ValidationUtil.isValidEmail(email)) {
            return false;
        }

        if (!ValidationUtil.isValidPassword(password)) {
            return false;
        }

        if (!ValidationUtil.isValidPhoneNumber(phoneNumber)) {
            return false;
        }

        if (!ValidationUtil.isValidAddress(address)) {
            return false;
        }

        // Check if email already exists
        if (userService.isEmailExists(email)) {
            return false;
        }

        return userService.registerCustomer(fullName, email, password, phoneNumber, address);
    }

    // Hall methods
    public List<Hall> getAvailableHalls() {
        return hallService.getAvailableHalls();
    }

    public List<Hall> getAllHalls() {
        return hallService.getAllHalls();
    }

    public Hall getHallById(String hallId) {
        return hallService.getHallById(hallId);
    }

    // Booking methods
    public Booking createBooking(String customerId, String hallId, String bookingDate,
                                 String startTime, String endTime, String remarks) throws BookingNotAllowedException {

        // Validate inputs
        if (!ValidationUtil.isValidBookingDate(bookingDate)) {
            throw new BookingNotAllowedException("Invalid booking date format");
        }

        if (!ValidationUtil.isValidTime(startTime) || !ValidationUtil.isValidTime(endTime)) {
            throw new BookingNotAllowedException("Invalid time format");
        }

        remarks = ValidationUtil.sanitizeInput(remarks);

        boolean success = bookingService.createBooking(customerId, hallId, bookingDate,
                startTime, endTime, remarks);
        if (success) {
            List<Booking> customerBookings = bookingService.getBookingsByCustomer(customerId);
            if (!customerBookings.isEmpty()) {
                return customerBookings.get(customerBookings.size() - 1);
            }
        }
        return null;
    }

    public List<Booking> getCustomerUpcomingBookings(String customerId) {
        return bookingService.getCustomerUpcomingBookings(customerId);
    }

    public List<Booking> getCustomerPastBookings(String customerId) {
        return bookingService.getCustomerPastBookings(customerId);
    }

    public List<Booking> getAllCustomerBookings(String customerId) {
        return bookingService.getBookingsByCustomer(customerId);
    }

    public boolean cancelBooking(String bookingId) throws BookingNotAllowedException {
        String currentDate = java.time.LocalDate.now().toString();
        return bookingService.cancelBooking(bookingId, currentDate);
    }

    public Booking getBookingById(String bookingId) {
        return bookingService.getBookingById(bookingId);
    }

    // Payment methods
    public Payment processPayment(String bookingId, double amount, String paymentMethod) throws PaymentFailedException {
        if (!ValidationUtil.isPositiveNumber(amount)) {
            throw new PaymentFailedException("Invalid payment amount");
        }
        return paymentService.processPayment(bookingId, amount, paymentMethod);
    }

    public Receipt generateReceipt(Payment payment) {
        return paymentService.generateReceipt(payment);
    }

    public List<Payment> getPaymentsForBooking(String bookingId) {
        return paymentService.getPaymentsByBooking(bookingId);
    }

    // Issue methods
    public Issue raiseIssue(String bookingId, String customerId, String description) {
        description = ValidationUtil.sanitizeInput(description);
        return issueService.createIssue(bookingId, customerId, description);
    }

    public List<Issue> getCustomerIssues(String customerId) {
        return issueService.getIssuesByCustomer(customerId);
    }

    // Profile methods
    public Customer getCustomerProfile(String customerId) {
        User user = userService.getUserById(customerId);
        if (user instanceof Customer) {
            return (Customer) user;
        }
        return null;
    }

    public boolean updateCustomerProfile(Customer customer) {
        // Validate updated information
        if (!ValidationUtil.isValidName(customer.getFullName())) {
            return false;
        }

        if (!ValidationUtil.isValidEmail(customer.getEmail())) {
            return false;
        }

        if (!ValidationUtil.isValidPhoneNumber(customer.getPhoneNumber())) {
            return false;
        }

        if (!ValidationUtil.isValidAddress(customer.getAddress())) {
            return false;
        }

        return userService.updateUser(customer);
    }

    public boolean changePassword(String customerId, String oldPassword, String newPassword) {
        Customer customer = getCustomerProfile(customerId);
        if (customer == null) {
            return false;
        }

        // Verify old password
        if (!customer.getPassword().equals(oldPassword)) {
            return false;
        }

        // Validate new password
        if (!ValidationUtil.isValidPassword(newPassword)) {
            return false;
        }

        customer.setPassword(newPassword);
        return userService.updateUser(customer);
    }
}