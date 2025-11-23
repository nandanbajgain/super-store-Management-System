package com.algoonity.superstore.ui;

import com.algoonity.superstore.model.InventoryAlert;
import com.algoonity.superstore.model.User;
import com.algoonity.superstore.model.WarehouseAdmin;
import com.algoonity.superstore.service.ServiceManager;
import com.algoonity.superstore.service.WarehouseService;

import javax.swing.*;
import java.util.List;

public class WarehouseAdminDashboard extends DashboardFrame {
    private final WarehouseService warehouseService;

    public WarehouseAdminDashboard(ServiceManager serviceManager, User currentUser) {
        super(serviceManager, currentUser, "Warehouse Admin Dashboard");
        this.warehouseService = serviceManager.getWarehouseService();
        // Show alerts on login
        showReorderAlerts();
    }

    private void showReorderAlerts() {
        // In a real system, the WarehouseAdmin object would be linked to a specific Warehouse ID.
        // For this demo, we'll assume the first warehouse in the list if the user is a WarehouseAdmin.
        String warehouseId = serviceManager.getData().getWarehouses().stream()
                .findFirst()
                .map(w -> w.getWarehouseId())
                .orElse(null);

        if (warehouseId == null) {
            showInfo("No warehouses configured yet.");
            return;
        }

        try {
            List<InventoryAlert> alerts = warehouseService.checkReorderAlerts(warehouseId);
            if (!alerts.isEmpty()) {
                StringBuilder sb = new StringBuilder("<html><b>Reorder Alerts for Warehouse:</b><br>");
                for (InventoryAlert alert : alerts) {
                    sb.append(String.format("Item: %s (Qty: %d, Reorder Point: %.2f)<br>",
                            alert.getItemCode(), alert.getCurrentQty(), alert.getReorderPoint()));
                }
                sb.append("</html>");
                JOptionPane.showMessageDialog(this, sb.toString(), "Inventory Alerts", JOptionPane.WARNING_MESSAGE);
            } else {
                showInfo("No reorder alerts at this time.");
            }
        } catch (Exception e) {
            showError("Error checking alerts: " + e.getMessage());
        }
    }

    @Override
    protected void setupDashboard(JTabbedPane tabbedPane) {
        // Tab 1: Inventory Management (Manage categories/subcategories/items for warehouse)
        tabbedPane.addTab("Inventory Management", new JLabel("Inventory Management Panel (TODO)", SwingConstants.CENTER));

        // Tab 2: Orders & Messages (Receive messages/orders from stores; fulfill or forward)
        tabbedPane.addTab("Orders & Messages", new JLabel("Orders & Messages Panel (TODO)", SwingConstants.CENTER));

        // Tab 3: Reports (Export inventory report (CSV))
        tabbedPane.addTab("Reports", new JLabel("Reports Panel (TODO)", SwingConstants.CENTER));
    }
}
