package com.algoonity.superstore.model;

import java.util.List;
import java.util.Objects;

public class Store {
    private String storeId;
    private String name;
    private String location;
    private String warehouseId; // ID of the warehouse this store is attached to
    private List<Category> categories; // Store-level categories (subset of warehouse categories)

    public Store() {
        // Default constructor for Jackson
    }

    public Store(String storeId, String name, String location, String warehouseId, List<Category> categories) {
        this.storeId = storeId;
        this.name = name;
        this.location = location;
        this.warehouseId = warehouseId;
        this.categories = categories;
    }

    // Getters and Setters
    public String getStoreId() {
        return storeId;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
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

    public String getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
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
        Store store = (Store) o;
        return Objects.equals(storeId, store.storeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(storeId);
    }

    @Override
    public String toString() {
        return "Store{" +
                "storeId='" + storeId + '\'' +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", warehouseId='" + warehouseId + '\'' +
                '}';
    }
}
