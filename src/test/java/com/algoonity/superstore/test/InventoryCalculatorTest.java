package com.algoonity.superstore.test;

import com.algoonity.superstore.model.Item;
import com.algoonity.superstore.util.InventoryCalculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryCalculatorTest {

    private static final double DELTA = 0.001; // Tolerance for double comparisons

    @Test
    void testCalculateEOQ() {
        // Input: D=100, K=1000, H=2
        // Expected: eoq = sqrt(2*100*1000/2) = sqrt(100000) = 316.2277
        double D = 100;
        double K = 1000;
        double H = 2;
        double expectedEOQ = 316.2277;

        double actualEOQ = InventoryCalculator.calculateEOQ(D, K, H);
        assertEquals(expectedEOQ, actualEOQ, DELTA, "EOQ calculation is incorrect");
    }

    @Test
    void testCalculateSafetyStock() {
        // Input: maxDailyUsage=10, maxLeadTime=5, avgDailyUsage=6, avgLeadTime=3
        // Expected: safetyStock = (10*5) - (6*3) = 50 - 18 = 32
        double maxDailyUsage = 10;
        double maxLeadTime = 5;
        double avgDailyUsage = 6;
        double avgLeadTime = 3;
        double expectedSafetyStock = 32.0;

        double actualSafetyStock = InventoryCalculator.calculateSafetyStock(maxDailyUsage, maxLeadTime, avgDailyUsage, avgLeadTime);
        assertEquals(expectedSafetyStock, actualSafetyStock, DELTA, "Safety Stock calculation is incorrect");
    }

    @Test
    void testCalculateReorderPoint() {
        // Input: avgDailyUsage=6, avgLeadTime=3, safetyStock=32
        // Expected: reorderPoint = (3*6) + 32 = 18 + 32 = 50
        double avgDailyUsage = 6;
        double avgLeadTime = 3;
        double safetyStock = 32;
        double expectedReorderPoint = 50.0;

        double actualReorderPoint = InventoryCalculator.calculateReorderPoint(avgDailyUsage, avgLeadTime, safetyStock);
        assertEquals(expectedReorderPoint, actualReorderPoint, DELTA, "Reorder Point calculation is incorrect");
    }

    @Test
    void testUpdateItemCalculations() {
        // Setup item with test data
        Item item = new Item();
        // EOQ fields
        item.setD(100);
        item.setK(1000);
        item.setH(2);
        // Safety Stock/Reorder Point fields
        item.setMaxDailyUsage(10);
        item.setMaxLeadTime(5);
        item.setAvgDailyUsage(6);
        item.setAvgLeadTime(3);

        // Perform calculation
        InventoryCalculator.updateItemCalculations(item);

        // Assertions
        assertEquals(316.2277, item.getEoq(), DELTA, "Item EOQ update is incorrect");
        assertEquals(32.0, item.getSafetyStock(), DELTA, "Item Safety Stock update is incorrect");
        assertEquals(50.0, item.getReorderPoint(), DELTA, "Item Reorder Point update is incorrect");
    }
}
