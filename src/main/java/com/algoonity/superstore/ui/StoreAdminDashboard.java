package com.algoonity.superstore.ui;

import com.algoonity.superstore.model.User;
import com.algoonity.superstore.service.ServiceManager;

import javax.swing.*;

public class StoreAdminDashboard extends DashboardFrame {

    public StoreAdminDashboard(ServiceManager serviceManager, User currentUser) {
        super(serviceManager, currentUser, "Store Admin Dashboard");
    }

    @Override
    protected void setupDashboard(JTabbedPane tabbedPane) {
        // Tab 1: Store Inventory (Manage store-level categories/items (subset))
        tabbedPane.addTab("Store Inventory", new JLabel("Store Inventory Panel (TODO)", SwingConstants.CENTER));

        // Tab 2: Ordering (Place orders to warehouse; view outgoing/incoming orders and message status)
        tabbedPane.addTab("Ordering & Status", new JLabel("Ordering & Status Panel (TODO)", SwingConstants.CENTER));
    }
}
