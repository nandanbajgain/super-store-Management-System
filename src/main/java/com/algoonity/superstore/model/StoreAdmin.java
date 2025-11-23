package com.algoonity.superstore.model;

public class StoreAdmin extends User {
    public StoreAdmin() {
        super();
        setRole(Role.STORE_ADMIN);
    }

    public StoreAdmin(String userId, String name, String password) {
        super(userId, name, password, Role.STORE_ADMIN);
    }
}
