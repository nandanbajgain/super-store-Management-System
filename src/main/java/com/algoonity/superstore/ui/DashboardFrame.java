package com.algoonity.superstore.ui;

import com.algoonity.superstore.model.User;
import com.algoonity.superstore.service.ServiceManager;

import javax.swing.*;
import java.awt.*;

public abstract class DashboardFrame extends JFrame {
    protected final ServiceManager serviceManager;
    protected final User currentUser;

    public DashboardFrame(ServiceManager serviceManager, User currentUser, String title) {
        this.serviceManager = serviceManager;
        this.currentUser = currentUser;
        setTitle(title + " - Logged in as: " + currentUser.getName() + " (" + currentUser.getRole() + ")");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Add a simple logout button
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> {
            new LoginScreen(serviceManager).setVisible(true);
            this.dispose();
        });

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.add(new JLabel("Welcome, " + currentUser.getName(), SwingConstants.LEFT), BorderLayout.WEST);
        headerPanel.add(logoutButton, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Initialize the main content area
        JTabbedPane tabbedPane = new JTabbedPane();
        add(tabbedPane, BorderLayout.CENTER);

        // Abstract method to be implemented by subclasses
        setupDashboard(tabbedPane);
    }

    protected abstract void setupDashboard(JTabbedPane tabbedPane);

    protected void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    protected void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
