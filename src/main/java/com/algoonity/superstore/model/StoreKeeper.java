package com.algoonity.superstore.model;

public class StoreKeeper extends User {
    public StoreKeeper() {
        super();
        setRole(Role.STORE_KEEPER);
    }

    public StoreKeeper(String userId, String name, String password) {
        super(userId, name, password, Role.STORE_KEEPER);
    }
}
