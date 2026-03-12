package com.hallsymphony.service;

import com.hallsymphony.model.user.*;
import com.hallsymphony.util.FileHandler;
import com.hallsymphony.util.IdGenerator;
import com.hallsymphony.exception.InvalidLoginException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UserService {

    private static final String USERS_FILE = "users.txt";

    public User authenticateUser(String email, String password) throws InvalidLoginException {
        List<String> userLines = FileHandler.readFromFile(USERS_FILE);

        for (String line : userLines) {
            String[] parts = line.split(";");
            if (parts.length >= 6) {
                String userId = parts[0];
                String fullName = parts[1];
                String userEmail = parts[2];
                String userPassword = parts[3];
                String status = parts[4];
                String userType = parts[5];

                if (userEmail.equals(email) && userPassword.equals(password)) {
                    if (!"ACTIVE".equals(status)) {
                        throw new InvalidLoginException("Account is blocked or inactive");
                    }

                    return createUserFromParts(parts);
                }
            }
        }
        throw new InvalidLoginException("Invalid email or password");
    }

    private User createUserFromParts(String[] parts) {
        String userId = parts[0];
        String fullName = parts[1];
        String email = parts[2];
        String password = parts[3];
        String status = parts[4];
        String userType = parts[5];

        if ("CUSTOMER".equals(userType)) {
            String phoneNumber = parts.length > 6 ? parts[6] : "";
            String address = parts.length > 7 ? parts[7] : "";
            String regDate = parts.length > 8 ? parts[8] : java.time.LocalDate.now().toString();
            return new Customer(userId, fullName, email, password, status, phoneNumber, address, regDate);
        } else if ("STAFF".equals(userType)) {
            String role = parts.length > 6 ? parts[6] : "";
            String staffId = parts.length > 7 ? parts[7] : "";
            String joinedDate = parts.length > 8 ? parts[8] : java.time.LocalDate.now().toString();

            switch (role) {
                case "SCHEDULER":
                    return new Scheduler(userId, fullName, email, password, status, staffId, joinedDate);
                case "ADMIN":
                    return new Administrator(userId, fullName, email, password, status, staffId, joinedDate);
                case "MANAGER":
                    return new Manager(userId, fullName, email, password, status, staffId, joinedDate);
                default:
                    return null;
            }
        }
        return null;
    }

    // Customer registration
    public boolean registerCustomer(String fullName, String email, String password,
                                    String phoneNumber, String address) {
        // Check if email already exists
        if (isEmailExists(email)) {
            return false;
        }

        String userId = IdGenerator.generateUserId();
        String regDate = java.time.LocalDate.now().toString();

        Customer customer = new Customer(userId, fullName, email, password, "ACTIVE",
                phoneNumber, address, regDate);

        String userData = customer.toString();
        return FileHandler.writeToFile(USERS_FILE, userData, true);
    }

    // Check if email exists
    public boolean isEmailExists(String email) {
        List<User> users = getAllUsers();
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }

    // Get user by email
    public User getUserByEmail(String email) {
        for (User user : getAllUsers()) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    // Get all users
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        List<String> lines = FileHandler.readFromFile(USERS_FILE);

        for (String line : lines) {
            String[] parts = line.split(";");
            if (parts.length >= 6) {
                User user = createUserFromParts(parts);
                if (user != null) {
                    users.add(user);
                }
            }
        }
        return users;
    }

    // Get all customers
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        for (User user : getAllUsers()) {
            if (user instanceof Customer) {
                customers.add((Customer) user);
            }
        }
        return customers;
    }

    // Get all staff
    public List<Staff> getAllStaff() {
        List<Staff> staffList = new ArrayList<>();
        for (User user : getAllUsers()) {
            if (user instanceof Staff) {
                staffList.add((Staff) user);
            }
        }
        return staffList;
    }

    // Get all schedulers
    public List<Scheduler> getAllSchedulers() {
        List<Scheduler> schedulers = new ArrayList<>();
        for (Staff staff : getAllStaff()) {
            if (staff instanceof Scheduler) {
                schedulers.add((Scheduler) staff);
            }
        }
        return schedulers;
    }

    // Get all administrators
    public List<Administrator> getAllAdministrators() {
        List<Administrator> admins = new ArrayList<>();
        for (Staff staff : getAllStaff()) {
            if (staff instanceof Administrator) {
                admins.add((Administrator) staff);
            }
        }
        return admins;
    }

    // Get all managers
    public List<Manager> getAllManagers() {
        List<Manager> managers = new ArrayList<>();
        for (Staff staff : getAllStaff()) {
            if (staff instanceof Manager) {
                managers.add((Manager) staff);
            }
        }
        return managers;
    }

    // Get users by status
    public List<User> getUsersByStatus(String status) {
        return getAllUsers().stream()
                .filter(u -> u.getStatus().equals(status))
                .collect(Collectors.toList());
    }

    // Update user
    public boolean updateUser(User user) {
        List<String> lines = FileHandler.readFromFile(USERS_FILE);
        List<String> updatedLines = new ArrayList<>();
        boolean updated = false;

        for (String line : lines) {
            String[] parts = line.split(";");
            if (parts.length >= 1 && parts[0].equals(user.getUserId())) {
                updatedLines.add(user.toString());
                updated = true;
            } else {
                updatedLines.add(line);
            }
        }

        if (updated) {
            return FileHandler.writeToFile(USERS_FILE, updatedLines, false);
        }
        return false;
    }

    // Block user
    public boolean blockUser(String userId) {
        User user = getUserById(userId);
        if (user != null) {
            user.setStatus("BLOCKED");
            return updateUser(user);
        }
        return false;
    }

    // Unblock user
    public boolean unblockUser(String userId) {
        User user = getUserById(userId);
        if (user != null) {
            user.setStatus("ACTIVE");
            return updateUser(user);
        }
        return false;
    }

    // Delete user
    public boolean deleteUser(String userId) {
        List<String> lines = FileHandler.readFromFile(USERS_FILE);
        List<String> updatedLines = new ArrayList<>();

        for (String line : lines) {
            String[] parts = line.split(";");
            if (parts.length >= 1 && !parts[0].equals(userId)) {
                updatedLines.add(line);
            }
        }

        return FileHandler.writeToFile(USERS_FILE, updatedLines, false);
    }

    // Get user by ID
    public User getUserById(String userId) {
        for (User user : getAllUsers()) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    // Add scheduler (for admin)
    public boolean addScheduler(String fullName, String email, String password, String joinedDate) {
        if (isEmailExists(email)) {
            return false;
        }

        String userId = IdGenerator.generateUserId();
        String staffId = "STF" + IdGenerator.generateNumericId(3);

        Scheduler scheduler = new Scheduler(userId, fullName, email, password, "ACTIVE", staffId, joinedDate);
        String userData = scheduler.toString();
        return FileHandler.writeToFile(USERS_FILE, userData, true);
    }

    // Add administrator (for system setup)
    public boolean addAdministrator(String fullName, String email, String password, String joinedDate) {
        if (isEmailExists(email)) {
            return false;
        }

        String userId = IdGenerator.generateUserId();
        String staffId = "ADM" + IdGenerator.generateNumericId(3);

        Administrator admin = new Administrator(userId, fullName, email, password, "ACTIVE", staffId, joinedDate);
        String userData = admin.toString();
        return FileHandler.writeToFile(USERS_FILE, userData, true);
    }

    // Add manager (for system setup)
    public boolean addManager(String fullName, String email, String password, String joinedDate) {
        if (isEmailExists(email)) {
            return false;
        }

        String userId = IdGenerator.generateUserId();
        String staffId = "MGR" + IdGenerator.generateNumericId(3);

        Manager manager = new Manager(userId, fullName, email, password, "ACTIVE", staffId, joinedDate);
        String userData = manager.toString();
        return FileHandler.writeToFile(USERS_FILE, userData, true);
    }

    // Get user count by type
    public int getUserCountByType(String userType) {
        switch (userType.toUpperCase()) {
            case "CUSTOMER":
                return getAllCustomers().size();
            case "SCHEDULER":
                return getAllSchedulers().size();
            case "ADMINISTRATOR":
                return getAllAdministrators().size();
            case "MANAGER":
                return getAllManagers().size();
            default:
                return 0;
        }
    }

    // Search users by name or email
    public List<User> searchUsers(String keyword) {
        String searchTerm = keyword.toLowerCase();
        return getAllUsers().stream()
                .filter(u -> u.getFullName().toLowerCase().contains(searchTerm) ||
                        u.getEmail().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }
}