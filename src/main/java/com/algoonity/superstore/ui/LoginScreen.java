package com.algoonity.superstore.ui;

import com.algoonity.superstore.model.Role;
import com.algoonity.superstore.model.User;
import com.algoonity.superstore.service.ServiceManager;
import com.algoonity.superstore.service.UserService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Arrays;

public class LoginScreen extends JFrame {
    private final ServiceManager serviceManager;
    private final UserService userService;

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<Role> roleComboBox;
    private JButton loginButton;

    public LoginScreen(ServiceManager serviceManager) {
        this.serviceManager = serviceManager;
        this.userService = serviceManager.getUserService();
        setTitle("Superstore Management System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null); // Center the window

        initComponents();
        layoutComponents();
    }

    private void initComponents() {
        usernameField = new JTextField(15);
        passwordField = new JPasswordField(15);
        roleComboBox = new JComboBox<>(Role.values());
        loginButton = new JButton("Login");

        loginButton.addActionListener(this::loginAction);
    }

    private void layoutComponents() {
        setLayout(new BorderLayout(10, 10));
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Labels
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Username:"), gbc);

        gbc.gridy = 1;
        formPanel.add(new JLabel("Password:"), gbc);

        gbc.gridy = 2;
        formPanel.add(new JLabel("Role:"), gbc);

        // Fields
        gbc.gridx = 1;
        gbc.gridy = 0;
        formPanel.add(usernameField, gbc);

        gbc.gridy = 1;
        formPanel.add(passwordField, gbc);

        gbc.gridy = 2;
        formPanel.add(roleComboBox, gbc);

        // Button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(loginButton);

        add(new JLabel("Welcome to Superstore Management", SwingConstants.CENTER), BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loginAction(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        Role selectedRole = (Role) roleComboBox.getSelectedItem();

        User user = userService.login(username, password);

        if (user == null) {
            JOptionPane.showMessageDialog(this, "Invalid username or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        } else if (user.getRole() != selectedRole) {
            JOptionPane.showMessageDialog(this,
                    "Role mismatch. You logged in as " + user.getRole() + ", but selected " + selectedRole + ".",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Login Successful as " + user.getRole(), "Success", JOptionPane.INFORMATION_MESSAGE);
            openDashboard(user);
            this.dispose();
        }
    }

    private void openDashboard(User user) {
        JFrame dashboard = null;
        switch (user.getRole()) {
            case SUPER_USER:
                dashboard = new SuperUserDashboard(serviceManager, user);
                break;
            case WAREHOUSE_ADMIN:
                dashboard = new WarehouseAdminDashboard(serviceManager, user);
                break;
            case STORE_ADMIN:
                dashboard = new StoreAdminDashboard(serviceManager, user);
                break;
            case WAREHOUSE_KEEPER:
            case STORE_KEEPER:
                dashboard = new KeeperView(serviceManager, user);
                break;
            case END_USER:
                dashboard = new EndUserView(serviceManager, user);
                break;
        }

        if (dashboard != null) {
            dashboard.setVisible(true);
        }
    }
}
