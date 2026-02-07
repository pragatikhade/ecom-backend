package com.example.demo;
import java.util.ArrayList;
import java.util.List;

public class ItemRepository {
    private List<Item> items = new ArrayList<>();
    private int nextId = 1;

    public Item addItem(String name, String description) {
        Item item = new Item(nextId++, name, description);
        items.add(item);
        return item;
    }

    public Item getItemById(int id) {
        return items.stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElse(null);
    }
    // get all
    public List<Item> getAll() {
        return items;
    }
}
