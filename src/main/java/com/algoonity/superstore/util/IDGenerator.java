package com.algoonity.superstore.util;

import java.util.UUID;

public class IDGenerator {

    /**
     * Generates a unique ID based on UUID.
     * @return A unique String ID.
     */
    public static String generateUniqueId() {
        return UUID.randomUUID().toString();
    }

    /**
     * Generates a unique ID with a prefix.
     * @param prefix The prefix for the ID (e.g., "USR-", "WH-").
     * @return A unique String ID with the specified prefix.
     */
    public static String generateUniqueId(String prefix) {
        return prefix + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
