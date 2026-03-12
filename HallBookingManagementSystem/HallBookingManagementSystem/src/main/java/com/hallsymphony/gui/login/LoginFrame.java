package com.hallsymphony.gui.login;

import com.hallsymphony.controller.LoginController;
import com.hallsymphony.exception.InvalidLoginException;
import com.hallsymphony.model.user.*;
import com.hallsymphony.gui.customer.CustomerDashboard;
import com.hallsymphony.gui.scheduler.SchedulerDashboard;
import com.hallsymphony.gui.admin.AdminDashboard;
import com.hallsymphony.gui.manager.ManagerDashboard;
import com.hallsymphony.gui.register.RegisterFrame;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private JComboBox<String> userTypeCombo;
    private JButton loginButton;
    private JButton registerButton;
    private LoginController loginController;

    public LoginFrame() {
        this.loginController = new LoginController();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Hall Symphony - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel titleLabel = new JLabel("Hall Booking Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(new Color(0, 102, 204));

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // User Type
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Login as:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        String[] userTypes = {"Select User Type", "Customer", "Scheduler", "Administrator", "Manager"};
        userTypeCombo = new JComboBox<>(userTypes);
        userTypeCombo.setPreferredSize(new Dimension(200, 30));
        formPanel.add(userTypeCombo, gbc);

        // Email
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        emailField = new JTextField(20);
        emailField.setPreferredSize(new Dimension(200, 30));
        formPanel.add(emailField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        passwordField = new JPasswordField(20);
        passwordField.setPreferredSize(new Dimension(200, 30));
        formPanel.add(passwordField, gbc);

        // Demo credentials label
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        JLabel demoLabel = new JLabel("Demo: admin@hallsymphony.com / admin123", SwingConstants.CENTER);
        demoLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        demoLabel.setForeground(Color.GRAY);
        formPanel.add(demoLabel, gbc);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(0, 153, 76));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setPreferredSize(new Dimension(120, 40));
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));

        registerButton = new JButton("Register");
        registerButton.setBackground(new Color(0, 102, 204));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setPreferredSize(new Dimension(120, 40));
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));

        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        // Add components
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Add action listeners
        loginButton.addActionListener(e -> performLogin());
        registerButton.addActionListener(e -> openRegisterFrame());

        // Enter key listener
        passwordField.addActionListener(e -> performLogin());
    }

    private void performLogin() {
        String userType = (String) userTypeCombo.getSelectedItem();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        // Validate user type selection
        if (userType == null || userType.equals("Select User Type")) {
            JOptionPane.showMessageDialog(this,
                    "Please select a user type",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter both email and password",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            User user = loginController.handleLogin(email, password, userType);

            // Open appropriate dashboard based on user type
            switch (userType) {
                case "Customer":
                    new CustomerDashboard((Customer) user).setVisible(true);
                    break;
                case "Scheduler":
                    new SchedulerDashboard((Scheduler) user).setVisible(true);
                    break;
                case "Administrator":
                    new AdminDashboard((Administrator) user).setVisible(true);
                    break;
                case "Manager":
                    new ManagerDashboard((Manager) user).setVisible(true);
                    break;
                default:
                    JOptionPane.showMessageDialog(this,
                            "Invalid user type",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
            }

            this.dispose(); // Close login window

        } catch (InvalidLoginException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openRegisterFrame() {
        new RegisterFrame(this).setVisible(true);
    }
}