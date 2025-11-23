package com.algoonity.superstore.ui;

import com.algoonity.superstore.model.User;
import com.algoonity.superstore.service.ServiceManager;

import javax.swing.*;

public class KeeperView extends DashboardFrame {

    public KeeperView(ServiceManager serviceManager, User currentUser) {
        super(serviceManager, currentUser, currentUser.getRole().toString().replace("_", " ") + " View");
    }

    @Override
    protected void setupDashboard(JTabbedPane tabbedPane) {
        // Tab 1: Inventory Adjustments (Inventory Inwards / Outwards forms)
        tabbedPane.addTab("Inventory Adjustments", new JLabel("Inventory Adjustments Panel (TODO)", SwingConstants.CENTER));

        // Tab 2: Transaction History
        tabbedPane.addTab("Transaction History", new JLabel("Transaction History Panel (TODO)", SwingConstants.CENTER));
    }
}
