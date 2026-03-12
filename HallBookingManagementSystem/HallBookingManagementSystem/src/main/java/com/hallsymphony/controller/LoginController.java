package com.hallsymphony.controller;

import com.hallsymphony.model.user.*;
import com.hallsymphony.service.UserService;
import com.hallsymphony.exception.InvalidLoginException;

public class LoginController {

    private UserService userService;

    public LoginController() {
        this.userService = new UserService();
    }

    public User handleLogin(String email, String password, String userType) throws InvalidLoginException {
        User user = userService.authenticateUser(email, password);

        // Verify that the user type matches
        if (user != null) {
            String actualUserType = getUserTypeString(user);
            if (!actualUserType.equalsIgnoreCase(userType)) {
                throw new InvalidLoginException("Invalid user type selected. You are registered as: " + actualUserType);
            }
        }

        return user;
    }

    private String getUserTypeString(User user) {
        if (user instanceof Customer) {
            return "Customer";
        } else if (user instanceof Scheduler) {
            return "Scheduler";
        } else if (user instanceof Administrator) {
            return "Administrator";
        } else if (user instanceof Manager) {
            return "Manager";
        }
        return "Unknown";
    }
}