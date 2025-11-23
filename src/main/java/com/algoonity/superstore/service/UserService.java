package com.algoonity.superstore.service;

import com.algoonity.superstore.model.Role;
import com.algoonity.superstore.model.SuperUser;
import com.algoonity.superstore.model.SuperstoreData;
import com.algoonity.superstore.model.User;
import com.algoonity.superstore.persistence.PersistenceService;
import com.algoonity.superstore.util.IDGenerator;

import java.util.List;
import java.util.stream.Collectors;

public class UserService {
    private SuperstoreData data;
    private PersistenceService persistenceService;

    public UserService(SuperstoreData data, PersistenceService persistenceService) {
        this.data = data;
        this.persistenceService = persistenceService;
        // Ensure a SuperUser exists for bootstrapping
        if (data.getUsers().isEmpty()) {
            User superUser = new SuperUser(IDGenerator.generateUniqueId("USR-"), "Super Admin", "admin123");
            data.getUsers().add(superUser);
            persistenceService.saveAll(data);
        }
    }

    /**
     * Authenticates a user.
     * @param username The user's name (used as a simple login ID for this demo).
     * @param password The user's password.
     * @return The authenticated User object, or null if login fails.
     */
    public User login(String username, String password) {
        return data.getUsers().stream()
                .filter(user -> user.getName().equalsIgnoreCase(username) && user.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }

    /**
     * Creates a new user. Only SuperUser can create other users in this simplified model.
     * @param creator The user performing the creation (must be SuperUser).
     * @param newUser The new User object to create.
     * @return The created User object.
     * @throws SecurityException if the creator does not have permission.
     * @throws IllegalArgumentException if a user with the same name already exists.
     */
    public User createUser(User creator, User newUser) {
        if (creator.getRole() != Role.SUPER_USER) {
            throw new SecurityException("Only SuperUsers can create new users.");
        }
        if (data.getUsers().stream().anyMatch(u -> u.getName().equalsIgnoreCase(newUser.getName()))) {
            throw new IllegalArgumentException("User with name '" + newUser.getName() + "' already exists.");
        }

        newUser.setUserId(IDGenerator.generateUniqueId("USR-"));
        data.getUsers().add(newUser);
        persistenceService.saveAll(data);
        return newUser;
    }

    /**
     * Lists users, optionally filtered by role.
     * @param roleFilter The role to filter by, or null for all users.
     * @return A list of users.
     */
    public List<User> listUsers(Role roleFilter) {
        if (roleFilter == null) {
            return data.getUsers();
        }
        return data.getUsers().stream()
                .filter(user -> user.getRole() == roleFilter)
                .collect(Collectors.toList());
    }
}
