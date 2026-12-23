package io.github.ratnakumar16.inventory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventoryServiceTest {
    @Test
    void adjustsStockAndReportsLowStockItems() {
        InventoryService inv = new InventoryService();
        inv.addItem(new InventoryService.Item("RES-1K", "Resistor 1k", "Passive", 10, 5));
        inv.addItem(new InventoryService.Item("CAP-10U", "Capacitor 10uF", "Passive", 20, 5));

        inv.adjustStock("RES-1K", -6);
        assertEquals(1, inv.findLowStock().size());
        assertEquals("RES-1K", inv.findLowStock().getFirst().sku());
        assertEquals(2, inv.findByCategory("passive").size());
        assertThrows(IllegalArgumentException.class, () -> inv.adjustStock("RES-1K", -5));
    }
}
