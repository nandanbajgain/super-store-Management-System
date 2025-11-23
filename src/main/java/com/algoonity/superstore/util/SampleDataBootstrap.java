package com.algoonity.superstore.util;

import com.algoonity.superstore.model.*;
import com.algoonity.superstore.service.ServiceManager;
import com.algoonity.superstore.service.WarehouseService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SampleDataBootstrap {

    public static void createSampleData(ServiceManager serviceManager) {
        SuperstoreData data = serviceManager.getData();
        WarehouseService warehouseService = serviceManager.getWarehouseService();

        // Check if data is already populated (beyond the initial SuperUser)
        if (data.getWarehouses().isEmpty()) {
            System.out.println("Bootstrapping sample data...");

            // 1. Create Users (SuperUser is already created by UserService)
            User whAdmin = new WarehouseAdmin(IDGenerator.generateUniqueId("USR-"), "WH Admin 1", "pass");
            User stAdmin = new StoreAdmin(IDGenerator.generateUniqueId("USR-"), "Store Admin 1", "pass");
            User whKeeper = new WarehouseKeeper(IDGenerator.generateUniqueId("USR-"), "WH Keeper 1", "pass");
            User stKeeper = new StoreKeeper(IDGenerator.generateUniqueId("USR-"), "Store Keeper 1", "pass");
            User endUser = new EndUser(IDGenerator.generateUniqueId("USR-"), "Customer 1", "pass");

            data.getUsers().addAll(Arrays.asList(whAdmin, stAdmin, whKeeper, stKeeper, endUser));

            // 2. Create Items
            Item item1 = createSampleItem("ITEM-001", "Laptop Pro", 1200.00, 10, 100, 1000, 2, 10, 5, 6.0, 3.0);
            Item item2 = createSampleItem("ITEM-002", "Mouse Wireless", 25.00, 50, 500, 500, 1, 5, 3, 2.0, 2.0);
            Item item3 = createSampleItem("ITEM-003", "Keyboard Mech", 75.00, 5, 200, 1000, 5, 15, 7, 8.0, 4.0);
            Item item4 = createSampleItem("ITEM-004", "Monitor 27in", 300.00, 2, 50, 500, 3, 8, 4, 4.0, 2.0);

            // 3. Create Categories and Subcategories
            Subcategory subcat1 = new Subcategory(IDGenerator.generateUniqueId("SUBCAT-"), "Laptops", new ArrayList<>(Arrays.asList(item1)));
            Subcategory subcat2 = new Subcategory(IDGenerator.generateUniqueId("SUBCAT-"), "Peripherals", new ArrayList<>(Arrays.asList(item2, item3)));
            Subcategory subcat3 = new Subcategory(IDGenerator.generateUniqueId("SUBCAT-"), "Displays", new ArrayList<>(Arrays.asList(item4)));

            Category cat1 = new Category(IDGenerator.generateUniqueId("CAT-"), "Electronics", new ArrayList<>(Arrays.asList(subcat1, subcat2, subcat3)));
            Category cat2 = new Category(IDGenerator.generateUniqueId("CAT-"), "Office Supplies", new ArrayList<>());

            // 4. Create Warehouse
            Warehouse warehouse1 = new Warehouse(IDGenerator.generateUniqueId("WH-"), "Central Warehouse", "New York", new ArrayList<>(), new ArrayList<>(Arrays.asList(cat1, cat2)));
            data.getWarehouses().add(warehouse1);

            // 5. Create Store
            Store store1 = new Store(IDGenerator.generateUniqueId("STR-"), "Downtown Store", "New York", warehouse1.getWarehouseId(), new ArrayList<>(Arrays.asList(cat1)));
            data.getStores().add(store1);

            // Link store to warehouse
            warehouse1.getStoreIds().add(store1.getStoreId());

            // 6. Save all data
            serviceManager.getPersistenceService().saveAll(data);
            System.out.println("Sample data successfully bootstrapped.");
        }
    }

    private static Item createSampleItem(String itemCode, String name, double cost, int qty, double D, double K, double H, int maxDU, int maxLT, double avgDU, double avgLT) {
        Item item = new Item();
        item.setItemCode(itemCode);
        item.setName(name);
        item.setDescription("Sample item: " + name);
        item.setCostPerUnit(cost);
        item.setInventoryQuantity(qty);
        item.setD(D);
        item.setK(K);
        item.setH(H);
        item.setMaxDailyUsage(maxDU);
        item.setMaxLeadTime(maxLT);
        item.setAvgDailyUsage(avgDU);
        item.setAvgLeadTime(avgLT);
        InventoryCalculator.updateItemCalculations(item);
        return item;
    }
}
