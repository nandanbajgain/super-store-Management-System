package com.algoonity.superstore.model;

public class WarehouseAdmin extends User {
    public WarehouseAdmin() {
        super();
        setRole(Role.WAREHOUSE_ADMIN);
    }

    public WarehouseAdmin(String userId, String name, String password) {
        super(userId, name, password, Role.WAREHOUSE_ADMIN);
    }
}
