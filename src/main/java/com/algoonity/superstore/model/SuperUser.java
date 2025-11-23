package com.algoonity.superstore.model;

public class SuperUser extends User {
    public SuperUser() {
        super();
        setRole(Role.SUPER_USER);
    }

    public SuperUser(String userId, String name, String password) {
        super(userId, name, password, Role.SUPER_USER);
    }
}
