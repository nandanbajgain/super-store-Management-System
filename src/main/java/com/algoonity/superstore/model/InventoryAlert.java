package com.algoonity.superstore.model;

import java.util.Objects;

public class InventoryAlert {
    private String alertId;
    private String itemCode;
    private String locationId; // Warehouse or Store ID
    private AlertType type;
    private int currentQty;
    private double reorderPoint;

    public InventoryAlert() {
        // Default constructor for Jackson
    }

    public InventoryAlert(String alertId, String itemCode, String locationId, AlertType type, int currentQty, double reorderPoint) {
        this.alertId = alertId;
        this.itemCode = itemCode;
        this.locationId = locationId;
        this.type = type;
        this.currentQty = currentQty;
        this.reorderPoint = reorderPoint;
    }

    // Getters and Setters
    public String getAlertId() {
        return alertId;
    }

    public void setAlertId(String alertId) {
        this.alertId = alertId;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public AlertType getType() {
        return type;
    }

    public void setType(AlertType type) {
        this.type = type;
    }

    public int getCurrentQty() {
        return currentQty;
    }

    public void setCurrentQty(int currentQty) {
        this.currentQty = currentQty;
    }

    public double getReorderPoint() {
        return reorderPoint;
    }

    public void setReorderPoint(double reorderPoint) {
        this.reorderPoint = reorderPoint;
    }

    // equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        InventoryAlert that = (InventoryAlert) o;
        return Objects.equals(alertId, that.alertId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alertId);
    }

    @Override
    public String toString() {
        return "InventoryAlert{" +
                "alertId='" + alertId + '\'' +
                ", itemCode='" + itemCode + '\'' +
                ", locationId='" + locationId + '\'' +
                ", type=" + type +
                ", currentQty=" + currentQty +
                ", reorderPoint=" + reorderPoint +
                '}';
    }
}
