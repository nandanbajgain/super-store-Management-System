package com.algoonity.superstore.model;

public class EndUser extends User {
    public EndUser() {
        super();
        setRole(Role.END_USER);
    }

    public EndUser(String userId, String name, String password) {
        super(userId, name, password, Role.END_USER);
    }
}
