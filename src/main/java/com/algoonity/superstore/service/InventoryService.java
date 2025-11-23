package com.algoonity.superstore.service;

import com.algoonity.superstore.model.Item;
import com.algoonity.superstore.model.SuperstoreData;
import com.algoonity.superstore.persistence.PersistenceService;

import java.util.Optional;

public class InventoryService {
    private SuperstoreData data;
    private PersistenceService persistenceService;
    private WarehouseService warehouseService;

    public InventoryService(SuperstoreData data, PersistenceService persistenceService, WarehouseService warehouseService) {
        this.data = data;
        this.persistenceService = persistenceService;
        this.warehouseService = warehouseService;
    }

    /**
     * Adjusts the inventory quantity of an item.
     * @param locationId The ID of the location (Warehouse or Store - currently unused, but kept for future expansion).
     * @param itemCode The code of the item to adjust.
     * @param delta The change in quantity (positive for inwards, negative for outwards).
     * @param performedBy The user who performed the adjustment (for logging/audit).
     * @return The updated Item object.
     */
    public Item adjustQuantity(String locationId, String itemCode, int delta, String performedBy) {
        Item item = warehouseService.findItemByCode(itemCode)
                .orElseThrow(() -> new IllegalArgumentException("Item not found: " + itemCode));

        int newQuantity = item.getInventoryQuantity() + delta;
        if (newQuantity < 0) {
            throw new IllegalArgumentException("Inventory quantity cannot be negative.");
        }

        item.setInventoryQuantity(newQuantity);
        // In a real system, we would log this transaction to an audit trail.
        persistenceService.saveAll(data);
        return item;
    }

    /**
     * Retrieves an item by its code.
     * @param itemCode The code of the item.
     * @return The Item object.
     */
    public Item getItem(String itemCode) {
        return warehouseService.findItemByCode(itemCode)
                .orElseThrow(() -> new IllegalArgumentException("Item not found: " + itemCode));
    }
}
