package com.algoonity.superstore.service;

import com.algoonity.superstore.model.SuperstoreData;
import com.algoonity.superstore.persistence.PersistenceService;

public class ServiceManager {
    private final SuperstoreData data;
    private final PersistenceService persistenceService;
    private final UserService userService;
    private final WarehouseService warehouseService;
    private final StoreService storeService;
    private final InventoryService inventoryService;

    public ServiceManager() {
        this.persistenceService = new PersistenceService();
        this.data = persistenceService.loadAll();

        // Initialize services with dependencies
        this.warehouseService = new WarehouseService(data, persistenceService);
        this.userService = new UserService(data, persistenceService);
        this.storeService = new StoreService(data, persistenceService, warehouseService);
        this.inventoryService = new InventoryService(data, persistenceService, warehouseService);
    }

    public SuperstoreData getData() {
        return data;
    }

    public PersistenceService getPersistenceService() {
        return persistenceService;
    }

    public UserService getUserService() {
        return userService;
    }

    public WarehouseService getWarehouseService() {
        return warehouseService;
    }

    public StoreService getStoreService() {
        return storeService;
    }

    public InventoryService getInventoryService() {
        return inventoryService;
    }
}
