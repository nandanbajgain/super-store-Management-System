package com.algoonity.superstore.model;

import java.util.Objects;

public class Item {
    private String itemCode;
    private String name;
    private String description;
    private double costPerUnit;
    private int inventoryQuantity;

    // EOQ fields
    private double D; // Annual Demand
    private double K; // Ordering Cost
    private double H; // Holding Cost

    // Usage/Lead times
    private int maxDailyUsage;
    private int maxLeadTime;
    private double avgDailyUsage;
    private double avgLeadTime;

    // Computed fields
    private double eoq;
    private double safetyStock;
    private double reorderPoint;

    public Item() {
        // Default constructor for Jackson
    }

    // Getters and Setters
    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getCostPerUnit() {
        return costPerUnit;
    }

    public void setCostPerUnit(double costPerUnit) {
        this.costPerUnit = costPerUnit;
    }

    public int getInventoryQuantity() {
        return inventoryQuantity;
    }

    public void setInventoryQuantity(int inventoryQuantity) {
        this.inventoryQuantity = inventoryQuantity;
    }

    public double getD() {
        return D;
    }

    public void setD(double d) {
        D = d;
    }

    public double getK() {
        return K;
    }

    public void setK(double k) {
        K = k;
    }

    public double getH() {
        return H;
    }

    public void setH(double h) {
        H = h;
    }

    public int getMaxDailyUsage() {
        return maxDailyUsage;
    }

    public void setMaxDailyUsage(int maxDailyUsage) {
        this.maxDailyUsage = maxDailyUsage;
    }

    public int getMaxLeadTime() {
        return maxLeadTime;
    }

    public void setMaxLeadTime(int maxLeadTime) {
        this.maxLeadTime = maxLeadTime;
    }

    public double getAvgDailyUsage() {
        return avgDailyUsage;
    }

    public void setAvgDailyUsage(double avgDailyUsage) {
        this.avgDailyUsage = avgDailyUsage;
    }

    public double getAvgLeadTime() {
        return avgLeadTime;
    }

    public void setAvgLeadTime(double avgLeadTime) {
        this.avgLeadTime = avgLeadTime;
    }

    public double getEoq() {
        return eoq;
    }

    public void setEoq(double eoq) {
        this.eoq = eoq;
    }

    public double getSafetyStock() {
        return safetyStock;
    }

    public void setSafetyStock(double safetyStock) {
        this.safetyStock = safetyStock;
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
        Item item = (Item) o;
        return Objects.equals(itemCode, item.itemCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemCode);
    }

    @Override
    public String toString() {
        return "Item{" +
                "itemCode='" + itemCode + '\'' +
                ", name='" + name + '\'' +
                ", inventoryQuantity=" + inventoryQuantity +
                ", reorderPoint=" + reorderPoint +
                '}';
    }
}
