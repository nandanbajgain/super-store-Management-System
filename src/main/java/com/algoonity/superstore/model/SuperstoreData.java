package com.algoonity.superstore.model;

import java.util.ArrayList;
import java.util.List;

public class SuperstoreData {
    private List<User> users;
    private List<Warehouse> warehouses;
    private List<Store> stores;
    private List<OrderRequest> orders;
    private List<Message> messages;
    private List<InventoryAlert> alerts;

    public SuperstoreData() {
        this.users = new ArrayList<>();
        this.warehouses = new ArrayList<>();
        this.stores = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.messages = new ArrayList<>();
        this.alerts = new ArrayList<>();
    }

    // Getters and Setters
    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<Store> getStores() {
        return stores;
    }

    public void setStores(List<Store> stores) {
        this.stores = stores;
    }

    public List<OrderRequest> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderRequest> orders) {
        this.orders = orders;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }

    public List<InventoryAlert> getAlerts() {
        return alerts;
    }

    public void setAlerts(List<InventoryAlert> alerts) {
        this.alerts = alerts;
    }
}
