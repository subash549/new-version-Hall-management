package com.hallsymphony.gui.register;

import com.hallsymphony.controller.CustomerController;
import com.hallsymphony.util.ValidationUtil;
import com.hallsymphony.gui.login.LoginFrame;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JDialog {

    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JTextField phoneField;
    private JTextArea addressArea;
    private JButton registerButton;
    private JButton cancelButton;

    private CustomerController customerController;

    public RegisterFrame(JFrame parent) {
        super(parent, "Customer Registration", true);
        this.customerController = new CustomerController();
        initializeUI();
    }

    private void initializeUI() {
        setSize(550, 750);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));

        // Header
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Form panel with scroll
        JPanel formPanel = createFormPanel();
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);




        // Button panel
        JPanel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel();
        header.setBackground(new Color(0, 102, 204));
        header.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("Create New Account");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Join Hall Symphony today!");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(titleLabel);
        header.add(Box.createRigidArea(new Dimension(0, 8)));
        header.add(subtitleLabel);

        return header;
    }

    private JPanel createFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(25, 25, 15, 25));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Full Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel nameLabel = new JLabel("Full Name *");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 12));
        form.add(nameLabel, gbc);

        gbc.gridy = 1;
        nameField = new JTextField(20);
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));
        nameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        form.add(nameField, gbc);

        // Email
        gbc.gridy = 2;
        JLabel emailLabel = new JLabel("Email Address *");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 12));
        form.add(emailLabel, gbc);

        gbc.gridy = 3;
        emailField = new JTextField(20);
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));
        emailField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        form.add(emailField, gbc);

        // Password
        gbc.gridy = 4;
        JLabel passwordLabel = new JLabel("Password *");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 12));
        form.add(passwordLabel, gbc);

        gbc.gridy = 5;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        form.add(passwordField, gbc);

        // Confirm Password
        gbc.gridy = 6;
        JLabel confirmLabel = new JLabel("Confirm Password *");
        confirmLabel.setFont(new Font("Arial", Font.BOLD, 12));
        form.add(confirmLabel, gbc);

        gbc.gridy = 7;
        confirmPasswordField = new JPasswordField(20);
        confirmPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));
        confirmPasswordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        form.add(confirmPasswordField, gbc);

        // Phone Number
        gbc.gridy = 8;
        JLabel phoneLabel = new JLabel("Phone Number *");
        phoneLabel.setFont(new Font("Arial", Font.BOLD, 12));
        form.add(phoneLabel, gbc);

        gbc.gridy = 9;
        phoneField = new JTextField(20);
        phoneField.setFont(new Font("Arial", Font.PLAIN, 14));
        phoneField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        form.add(phoneField, gbc);

        // Address
        gbc.gridy = 10;
        JLabel addressLabel = new JLabel("Address *");
        addressLabel.setFont(new Font("Arial", Font.BOLD, 12));
        form.add(addressLabel, gbc);

        gbc.gridy = 11;
        addressArea = new JTextArea(3, 20);
        addressArea.setFont(new Font("Arial", Font.PLAIN, 14));
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        addressArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        JScrollPane scrollPane = new JScrollPane(addressArea);
        scrollPane.setBorder(null);
        form.add(scrollPane, gbc);

        // Required fields note
        gbc.gridy = 12;
        JLabel requiredLabel = new JLabel("* Required fields");
        requiredLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        requiredLabel.setForeground(Color.GRAY);
        form.add(requiredLabel, gbc);

        return form;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 20, 25, 20));

        registerButton = new JButton("Create Account");
        registerButton.setBackground(new Color(0, 153, 76));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.setPreferredSize(new Dimension(160, 45));
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.addActionListener(e -> performRegistration());

        cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(220, 53, 69));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.setPreferredSize(new Dimension(120, 45));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorderPainted(false);
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.addActionListener(e -> dispose());

        panel.add(registerButton);
        panel.add(cancelButton);

        return panel;
    }

    private void performRegistration() {
        // Get values
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        String phone = phoneField.getText().trim();
        String address = addressArea.getText().trim();

        // Validate inputs
        if (name.isEmpty() || email.isEmpty() || password.isEmpty() ||
                confirmPassword.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            showError("Please fill in all required fields");
            return;
        }

        if (!ValidationUtil.isValidEmail(email)) {
            showError("Please enter a valid email address");
            return;
        }

        if (!ValidationUtil.isValidPassword(password)) {
            showError("Password must be at least 6 characters long");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showError("Passwords do not match");
            return;
        }

        if (!ValidationUtil.isValidPhoneNumber(phone)) {
            showError("Please enter a valid phone number (10-11 digits)");
            return;
        }

        // Disable button during registration
        registerButton.setEnabled(false);
        registerButton.setText("Creating Account...");

        // Perform registration in background
        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return customerController.registerCustomer(name, email, password, phone, address);
            }

            @Override
            protected void done() {
                try {
                    boolean success = get();

                    if (success) {
                        JOptionPane.showMessageDialog(RegisterFrame.this,
                                "<html><center>Registration successful!<br>You can now login with your credentials.</center></html>",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                        dispose();
                    } else {
                        showError("Registration failed. Email might already be in use.");
                        registerButton.setEnabled(true);
                        registerButton.setText("Create Account");
                    }
                } catch (Exception ex) {
                    showError("An error occurred: " + ex.getMessage());
                    registerButton.setEnabled(true);
                    registerButton.setText("Create Account");
                }
            }
        };

        worker.execute();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this,
                message,
                "Registration Error",
                JOptionPane.ERROR_MESSAGE);
    }
}