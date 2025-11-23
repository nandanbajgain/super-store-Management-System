package com.algoonity.superstore.ui;

import com.algoonity.superstore.model.User;
import com.algoonity.superstore.service.ServiceManager;

import javax.swing.*;

public class SuperUserDashboard extends DashboardFrame {

    public SuperUserDashboard(ServiceManager serviceManager, User currentUser) {
        super(serviceManager, currentUser, "SuperUser Dashboard");
    }

    @Override
    protected void setupDashboard(JTabbedPane tabbedPane) {
        // Tab 1: User Management (Create/Edit Admins)
        tabbedPane.addTab("User Management", new JLabel("User Management Panel (TODO)", SwingConstants.CENTER));

        // Tab 2: Warehouse/Store Management (Create/Edit/Delete warehouses, stores)
        tabbedPane.addTab("Location Management", new JLabel("Location Management Panel (TODO)", SwingConstants.CENTER));

        // Tab 3: System Reports (View system-wide reports)
        tabbedPane.addTab("System Reports", new JLabel("System Reports Panel (TODO)", SwingConstants.CENTER));
    }
}
