package com.algoonity.superstore.util;

import com.algoonity.superstore.model.Item;

public class InventoryCalculator {

    /**
     * Calculates the Economic Order Quantity (EOQ).
     * Formula: eoq = sqrt(2 * D * K / H)
     * @param D Annual Demand
     * @param K Ordering Cost
     * @param H Holding Cost
     * @return The calculated EOQ.
     */
    public static double calculateEOQ(double D, double K, double H) {
        if (H == 0) {
            return 0.0; // Avoid division by zero, though H should be > 0 in practice
        }
        return Math.sqrt(2 * D * K / H);
    }

    /**
     * Calculates the Safety Stock.
     * Formula: Safety stock = (maxDailyUsage * maxLeadTime) - (avgDailyUsage * avgLeadTime)
     * @param maxDailyUsage Maximum daily usage
     * @param maxLeadTime Maximum lead time (in days)
     * @param avgDailyUsage Average daily usage
     * @param avgLeadTime Average lead time (in days)
     * @return The calculated Safety Stock.
     */
    public static double calculateSafetyStock(double maxDailyUsage, double maxLeadTime, double avgDailyUsage, double avgLeadTime) {
        return (maxDailyUsage * maxLeadTime) - (avgDailyUsage * avgLeadTime);
    }

    /**
     * Calculates the Reorder Point.
     * Formula: Reorder point = (avgLeadTime * avgDailyUsage) + safetyStock
     * @param avgDailyUsage Average daily usage
     * @param avgLeadTime Average lead time (in days)
     * @param safetyStock Pre-calculated safety stock
     * @return The calculated Reorder Point.
     */
    public static double calculateReorderPoint(double avgDailyUsage, double avgLeadTime, double safetyStock) {
        return (avgLeadTime * avgDailyUsage) + safetyStock;
    }

    /**
     * Updates the computed inventory fields (EOQ, Safety Stock, Reorder Point) on an Item object.
     * @param item The Item object to update.
     */
    public static void updateItemCalculations(Item item) {
        // 1. Calculate EOQ
        double eoq = calculateEOQ(item.getD(), item.getK(), item.getH());
        item.setEoq(eoq);

        // 2. Calculate Safety Stock
        double safetyStock = calculateSafetyStock(
                item.getMaxDailyUsage(),
                item.getMaxLeadTime(),
                item.getAvgDailyUsage(),
                item.getAvgLeadTime()
        );
        item.setSafetyStock(safetyStock);

        // 3. Calculate Reorder Point
        double reorderPoint = calculateReorderPoint(
                item.getAvgDailyUsage(),
                item.getAvgLeadTime(),
                safetyStock
        );
        item.setReorderPoint(reorderPoint);
    }
}
