package com.algoonity.superstore.model;

import java.util.List;
import java.util.Objects;

public class Subcategory {
    private String subcategoryId;
    private String name;
    private List<Item> items;

    public Subcategory() {
        // Default constructor for Jackson
    }

    public Subcategory(String subcategoryId, String name, List<Item> items) {
        this.subcategoryId = subcategoryId;
        this.name = name;
        this.items = items;
    }

    // Getters and Setters
    public String getSubcategoryId() {
        return subcategoryId;
    }

    public void setSubcategoryId(String subcategoryId) {
        this.subcategoryId = subcategoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    // equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Subcategory that = (Subcategory) o;
        return Objects.equals(subcategoryId, that.subcategoryId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(subcategoryId);
    }

    @Override
    public String toString() {
        return "Subcategory{" +
                "subcategoryId='" + subcategoryId + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
