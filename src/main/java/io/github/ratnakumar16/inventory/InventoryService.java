package io.github.ratnakumar16.inventory;

import java.util.*;

public final class InventoryService {
    public record Item(String sku, String name, String category, int quantity, int reorderLevel) {
        public Item {
            if (sku == null || sku.isBlank() || name == null || name.isBlank() || category == null || category.isBlank()) {
                throw new IllegalArgumentException("SKU, name, and category are required");
            }
            if (quantity < 0 || reorderLevel < 0) throw new IllegalArgumentException("Quantity and reorder level must be non-negative");
        }
        public boolean isLowStock() { return quantity <= reorderLevel; }
    }

    private final Map<String, Item> items = new LinkedHashMap<>();

    public void addItem(Item item) {
        Objects.requireNonNull(item);
        if (items.putIfAbsent(item.sku(), item) != null) throw new IllegalArgumentException("Duplicate SKU: " + item.sku());
    }

    public Item adjustStock(String sku, int delta) {
        Item current = items.get(sku);
        if (current == null) throw new NoSuchElementException("Unknown SKU: " + sku);
        long updatedQty = (long) current.quantity() + delta;
        if (updatedQty < 0 || updatedQty > Integer.MAX_VALUE) throw new IllegalArgumentException("Resulting quantity out of bounds");
        Item updated = new Item(current.sku(), current.name(), current.category(), (int) updatedQty, current.reorderLevel());
        items.put(sku, updated);
        return updated;
    }

    public List<Item> findLowStock() {
        return items.values().stream().filter(Item::isLowStock).toList();
    }

    public List<Item> findByCategory(String category) {
        return items.values().stream().filter(i -> i.category().equalsIgnoreCase(category)).toList();
    }
}
