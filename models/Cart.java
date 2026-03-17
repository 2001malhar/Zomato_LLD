import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Item, Integer> items; // Item and its quantity

    public Map<Item, Integer> getItems() {
        return items;
    }

    public void addItem(Item item, int quantity) {
        this.items.put(item, this.items.getOrDefault(item, 0) + quantity);
    }

    public void removeItem(Item item, int quantity) {
        if (this.items.containsKey(item)) {
            int currentQty = this.items.get(item);
            if (currentQty <= quantity) {
                this.items.remove(item);
            } else {
                this.items.put(item, currentQty - quantity);
            }
        }
    }

    public boolean isEmpty() { return items.isEmpty(); }
    public void clear() { items.clear(); }

    public Map<Item, Integer> getItemsCopy() {
        return new HashMap<>(items);
    }

}
