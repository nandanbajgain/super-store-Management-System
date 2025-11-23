package com.algoonity.superstore.model;

import java.util.List;
import java.util.Objects;

public class Warehouse {
    private String warehouseId;
    private String name;
    private String location;
    private List<String> storeIds; // Stores associated with this warehouse
    private List<Category> categories;

    public Warehouse() {
        // Default constructor for Jackson
    }

    public Warehouse(String warehouseId, String name, String location, List<String> storeIds, List<Category> categories) {
        this.warehouseId = warehouseId;
        this.name = name;
        this.location = location;
        this.storeIds = storeIds;
        this.categories = categories;
    }

    // Getters and Setters
    public String getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<String> getStoreIds() {
        return storeIds;
    }

    public void setStoreIds(List<String> storeIds) {
        this.storeIds = storeIds;
    }

    public List<Category> getCategories() {
        return categories;
    }

    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }

    // equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Warehouse warehouse = (Warehouse) o;
        return Objects.equals(warehouseId, warehouse.warehouseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(warehouseId);
    }

    @Override
    public String toString() {
        return "Warehouse{" +
                "warehouseId='" + warehouseId + '\'' +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}
