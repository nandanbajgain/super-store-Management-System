package com.algoonity.superstore.ui;

import com.algoonity.superstore.model.User;
import com.algoonity.superstore.service.ServiceManager;

import javax.swing.*;

public class EndUserView extends DashboardFrame {

    public EndUserView(ServiceManager serviceManager, User currentUser) {
        super(serviceManager, currentUser, "End User View");
    }

    @Override
    protected void setupDashboard(JTabbedPane tabbedPane) {
        // Tab 1: Browse (Read-only browsing: choose store → category → subcategory → items)
        tabbedPane.addTab("Browse Inventory", new JLabel("Browse Inventory Panel (TODO)", SwingConstants.CENTER));

        // Tab 2: Search (Search and alphabetical sort, filter by availability)
        tabbedPane.addTab("Search & Filter", new JLabel("Search & Filter Panel (TODO)", SwingConstants.CENTER));
    }
}
