import java.util.LinkedHashMap;
import java.util.Map;

public final class Inventory {
    public record Item(String id, String name, int quantity) { }
    private final Map<String, Item> items = new LinkedHashMap<>();
    public void add(String id, String name, int quantity) {
        if (id == null || id.isBlank() || name == null || name.isBlank() || quantity < 0) throw new IllegalArgumentException("invalid item fields");
        if (items.putIfAbsent(id, new Item(id, name, quantity)) != null) throw new IllegalArgumentException("duplicate item ID");
    }
    public Item adjust(String id, int delta) {
        Item item = items.get(id);
        if (item == null || (long)item.quantity() + delta < 0 || (long)item.quantity() + delta > Integer.MAX_VALUE) throw new IllegalArgumentException("unknown item or invalid quantity");
        Item updated = new Item(item.id(), item.name(), item.quantity() + delta); items.put(id, updated); return updated;
    }
    public Map<String, Item> snapshot() { return Map.copyOf(items); }
}
