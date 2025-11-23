package com.algoonity.superstore.service;

import com.algoonity.superstore.model.*;
import com.algoonity.superstore.persistence.PersistenceService;
import com.algoonity.superstore.util.IDGenerator;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

public class StoreService {
    private SuperstoreData data;
    private PersistenceService persistenceService;
    private WarehouseService warehouseService; // Dependency for item lookup

    public StoreService(SuperstoreData data, PersistenceService persistenceService, WarehouseService warehouseService) {
        this.data = data;
        this.persistenceService = persistenceService;
        this.warehouseService = warehouseService;
    }

    // Helper to find a store
    private Optional<Store> findStore(String storeId) {
        return data.getStores().stream()
                .filter(s -> s.getStoreId().equals(storeId))
                .findFirst();
    }

    /**
     * Places an order from a store to its assigned warehouse.
     * @param storeId The ID of the store placing the order.
     * @param itemCode The code of the item to order.
     * @param qty The quantity to order.
     * @return The created OrderRequest.
     */
    public OrderRequest placeOrder(String storeId, String itemCode, int qty) {
        Store store = findStore(storeId)
                .orElseThrow(() -> new IllegalArgumentException("Store not found: " + storeId));

        warehouseService.findItemByCode(itemCode)
                .orElseThrow(() -> new IllegalArgumentException("Item not found: " + itemCode));

        if (store.getWarehouseId() == null) {
            throw new IllegalStateException("Store is not linked to a warehouse.");
        }

        OrderRequest order = new OrderRequest(
                IDGenerator.generateUniqueId("ORD-"),
                storeId,
                store.getWarehouseId(),
                itemCode,
                qty,
                LocalDate.now(),
                OrderStatus.PENDING
        );

        data.getOrders().add(order);
        persistenceService.saveAll(data);

        // Send a message to the warehouse admin about the new order
        sendMessage(new Message(
                IDGenerator.generateUniqueId("MSG-"),
                storeId,
                store.getWarehouseId(), // Simplified: send to warehouse ID, admin will see it
                "New Order Request: " + itemCode,
                String.format("Store %s placed an order for %d units of item %s.", store.getName(), qty, itemCode),
                LocalDateTime.now(),
                false
        ));

        return order;
    }

    /**
     * Sends a message from one entity (Store/Warehouse/User) to another.
     * @param msg The message to send.
     * @return The sent Message object.
     */
    public Message sendMessage(Message msg) {
        data.getMessages().add(msg);
        persistenceService.saveAll(data);
        return msg;
    }
}
