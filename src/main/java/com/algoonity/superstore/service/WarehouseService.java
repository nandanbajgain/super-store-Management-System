package com.algoonity.superstore.service;

import com.algoonity.superstore.model.*;
import com.algoonity.superstore.persistence.PersistenceService;
import com.algoonity.superstore.util.IDGenerator;
import com.algoonity.superstore.util.InventoryCalculator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class WarehouseService {
    private SuperstoreData data;
    private PersistenceService persistenceService;

    public WarehouseService(SuperstoreData data, PersistenceService persistenceService) {
        this.data = data;
        this.persistenceService = persistenceService;
    }

    // Helper to find a warehouse
    private Optional<Warehouse> findWarehouse(String warehouseId) {
        return data.getWarehouses().stream()
                .filter(w -> w.getWarehouseId().equals(warehouseId))
                .findFirst();
    }

    // Helper to find a category within a warehouse
    private Optional<Category> findCategory(Warehouse warehouse, String categoryId) {
        return warehouse.getCategories().stream()
                .filter(c -> c.getCategoryId().equals(categoryId))
                .findFirst();
    }

    // Helper to find a subcategory within a category
    private Optional<Subcategory> findSubcategory(Category category, String subcategoryId) {
        return category.getSubcategories().stream()
                .filter(s -> s.getSubcategoryId().equals(subcategoryId))
                .findFirst();
    }

    // Helper to find an item by itemCode across all warehouses
    public Optional<Item> findItemByCode(String itemCode) {
        return data.getWarehouses().stream()
                .flatMap(w -> w.getCategories().stream())
                .flatMap(c -> c.getSubcategories().stream())
                .flatMap(s -> s.getItems().stream())
                .filter(i -> i.getItemCode().equals(itemCode))
                .findFirst();
    }

    /**
     * Adds a new category to a warehouse.
     */
    public Category addCategory(String warehouseId, Category cat) {
        Warehouse warehouse = findWarehouse(warehouseId)
                .orElseThrow(() -> new IllegalArgumentException("Warehouse not found: " + warehouseId));

        cat.setCategoryId(IDGenerator.generateUniqueId("CAT-"));
        if (warehouse.getCategories() == null) {
            warehouse.setCategories(new ArrayList<>());
        }
        warehouse.getCategories().add(cat);
        persistenceService.saveAll(data);
        return cat;
    }

    /**
     * Adds a new subcategory to a category.
     */
    public Subcategory addSubcategory(String categoryId, Subcategory sub) {
        Category category = data.getWarehouses().stream()
                .flatMap(w -> w.getCategories().stream())
                .filter(c -> c.getCategoryId().equals(categoryId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + categoryId));

        sub.setSubcategoryId(IDGenerator.generateUniqueId("SUBCAT-"));
        if (category.getSubcategories() == null) {
            category.setSubcategories(new ArrayList<>());
        }
        category.getSubcategories().add(sub);
        persistenceService.saveAll(data);
        return sub;
    }

    /**
     * Adds a new item to a subcategory.
     */
    public Item addItem(String subcategoryId, Item item) {
        Subcategory subcategory = data.getWarehouses().stream()
                .flatMap(w -> w.getCategories().stream())
                .flatMap(c -> c.getSubcategories().stream())
                .filter(s -> s.getSubcategoryId().equals(subcategoryId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Subcategory not found: " + subcategoryId));

        item.setItemCode(IDGenerator.generateUniqueId("ITEM-"));
        InventoryCalculator.updateItemCalculations(item); // Calculate initial EOQ, SS, RP

        if (subcategory.getItems() == null) {
            subcategory.setItems(new ArrayList<>());
        }
        subcategory.getItems().add(item);
        persistenceService.saveAll(data);
        return item;
    }

    /**
     * Updates fields of an existing item.
     */
    public Item updateItemFields(String itemCode, Map<String, Object> changes) {
        Item item = findItemByCode(itemCode)
                .orElseThrow(() -> new IllegalArgumentException("Item not found: " + itemCode));

        // Simplified reflection-less update for demo purposes
        changes.forEach((key, value) -> {
            switch (key) {
                case "name": item.setName((String) value); break;
                case "description": item.setDescription((String) value); break;
                case "costPerUnit": item.setCostPerUnit((Double) value); break;
                case "D": item.setD((Double) value); break;
                case "K": item.setK((Double) value); break;
                case "H": item.setH((Double) value); break;
                case "maxDailyUsage": item.setMaxDailyUsage((Integer) value); break;
                case "maxLeadTime": item.setMaxLeadTime((Integer) value); break;
                case "avgDailyUsage": item.setAvgDailyUsage((Double) value); break;
                case "avgLeadTime": item.setAvgLeadTime((Double) value); break;
                // inventoryQuantity is handled by InventoryService
                default:
                    // Ignore unknown fields
            }
        });

        InventoryCalculator.updateItemCalculations(item); // Recalculate after field changes
        persistenceService.saveAll(data);
        return item;
    }

    /**
     * Checks for items whose inventory quantity is at or below the reorder point.
     * @param warehouseId The ID of the warehouse to check.
     * @return A list of InventoryAlerts, sorted by reorder point (lowest first).
     */
    public List<InventoryAlert> checkReorderAlerts(String warehouseId) {
        Warehouse warehouse = findWarehouse(warehouseId)
                .orElseThrow(() -> new IllegalArgumentException("Warehouse not found: " + warehouseId));

        List<InventoryAlert> alerts = warehouse.getCategories().stream()
                .flatMap(c -> c.getSubcategories().stream())
                .flatMap(s -> s.getItems().stream())
                .filter(item -> item.getInventoryQuantity() <= item.getReorderPoint())
                .map(item -> new InventoryAlert(
                        IDGenerator.generateUniqueId("ALERT-"),
                        item.getItemCode(),
                        warehouseId,
                        item.getInventoryQuantity() == 0 ? AlertType.OUT_OF_STOCK : AlertType.REORDER_POINT_REACHED,
                        item.getInventoryQuantity(),
                        item.getReorderPoint()
                ))
                .sorted((a1, a2) -> {
                    // Sort: 0 quantity items first, then by reorder point (lowest first)
                    if (a1.getCurrentQty() == 0 && a2.getCurrentQty() != 0) return -1;
                    if (a1.getCurrentQty() != 0 && a2.getCurrentQty() == 0) return 1;
                    return Double.compare(a1.getReorderPoint(), a2.getReorderPoint());
                })
                .collect(Collectors.toList());

        // Update the global alerts list (optional, but useful for persistence)
        data.getAlerts().addAll(alerts);
        // Note: We don't save here, as this is a read operation. The caller service will handle saving if needed.
        return alerts;
    }

    // SuperUser methods for managing warehouses and stores
    public Warehouse createWarehouse(Warehouse warehouse) {
        warehouse.setWarehouseId(IDGenerator.generateUniqueId("WH-"));
        data.getWarehouses().add(warehouse);
        persistenceService.saveAll(data);
        return warehouse;
    }

    public Store createStore(Store store) {
        store.setStoreId(IDGenerator.generateUniqueId("STR-"));
        data.getStores().add(store);
        // Also link the store to its warehouse
        findWarehouse(store.getWarehouseId()).ifPresent(wh -> {
            if (wh.getStoreIds() == null) wh.setStoreIds(new ArrayList<>());
            wh.getStoreIds().add(store.getStoreId());
        });
        persistenceService.saveAll(data);
        return store;
    }
}
