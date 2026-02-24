package com.ctse.itemservice.service;

import com.ctse.itemservice.model.Item;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ItemService {

    private Map<Long, Item> itemStore = new HashMap<>();
    private Long idCounter = 1L;

    public ItemService() {
        // Initialize with sample data
        Item item1 = new Item(1L, "Laptop", "High performance laptop", 999.99, 10);
        Item item2 = new Item(2L, "Mouse", "Wireless mouse", 29.99, 50);
        Item item3 = new Item(3L, "Keyboard", "Mechanical keyboard", 79.99, 25);
        itemStore.put(1L, item1);
        itemStore.put(2L, item2);
        itemStore.put(3L, item3);
        idCounter = 4L;
    }

    public List<Item> getAllItems() {
        return new java.util.ArrayList<>(itemStore.values());
    }

    public Item getItemById(Long id) {
        return itemStore.get(id);
    }

    public Item createItem(Item item) {
        item.setId(idCounter++);
        itemStore.put(item.getId(), item);
        return item;
    }

    public Item updateItem(Long id, Item itemDetails) {
        if (itemStore.containsKey(id)) {
            Item item = itemStore.get(id);
            if (itemDetails.getName() != null)
                item.setName(itemDetails.getName());
            if (itemDetails.getDescription() != null)
                item.setDescription(itemDetails.getDescription());
            if (itemDetails.getPrice() != null)
                item.setPrice(itemDetails.getPrice());
            if (itemDetails.getQuantity() != null)
                item.setQuantity(itemDetails.getQuantity());
            return item;
        }
        return null;
    }

    public boolean deleteItem(Long id) {
        return itemStore.remove(id) != null;
    }
}
