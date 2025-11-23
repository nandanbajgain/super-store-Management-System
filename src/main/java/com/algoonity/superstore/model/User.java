package com.algoonity.superstore.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.util.Objects;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "roleType")
@JsonSubTypes({
        @JsonSubTypes.Type(value = SuperUser.class, name = "SUPER_USER"),
        @JsonSubTypes.Type(value = WarehouseAdmin.class, name = "WAREHOUSE_ADMIN"),
        @JsonSubTypes.Type(value = StoreAdmin.class, name = "STORE_ADMIN"),
        @JsonSubTypes.Type(value = WarehouseKeeper.class, name = "WAREHOUSE_KEEPER"),
        @JsonSubTypes.Type(value = StoreKeeper.class, name = "STORE_KEEPER"),
        @JsonSubTypes.Type(value = EndUser.class, name = "END_USER")
})
public abstract class User {
    private String userId;
    private String name;
    private String password; // In a real app, this would be hashed
    private Role role;

    public User() {
        // Default constructor for Jackson
    }

    public User(String userId, String name, String password, Role role) {
        this.userId = userId;
        this.name = name;
        this.password = password;
        this.role = role;
    }

    // Getters and Setters
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    // equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(userId, user.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", role=" + role +
                '}';
    }
}
