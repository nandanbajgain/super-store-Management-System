package com.algoonity.superstore.main;

import com.algoonity.superstore.service.ServiceManager;
import com.algoonity.superstore.ui.LoginScreen;
import com.algoonity.superstore.util.SampleDataBootstrap;

import javax.swing.*;

public class SuperstoreApp {
    private static ServiceManager serviceManager;

    public static void main(String[] args) {
        // Initialize the Service Manager and load data
        serviceManager = new ServiceManager();
        
        // Bootstrap sample data if necessary
        SampleDataBootstrap.createSampleData(serviceManager);

        // Use the system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Ignore if setting L&F fails
        }

        // Run the GUI on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            LoginScreen loginScreen = new LoginScreen(serviceManager);
            loginScreen.setVisible(true);
        });
    }

    public static ServiceManager getServiceManager() {
        return serviceManager;
    }
}
