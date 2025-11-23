package com.algoonity.superstore.model;

public class WarehouseKeeper extends User {
    public WarehouseKeeper() {
        super();
        setRole(Role.WAREHOUSE_KEEPER);
    }

    public WarehouseKeeper(String userId, String name, String password) {
        super(userId, name, password, Role.WAREHOUSE_KEEPER);
    }
}
