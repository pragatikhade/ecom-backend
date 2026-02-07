package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "*", allowedHeaders = "*")
    
public class ItemController {
    private ItemRepository repository = new ItemRepository();

    @PostMapping
    public Item addItem(@RequestBody Item item) {
        if (item.getName() == null || item.getName().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        return repository.addItem(item.getName(), item.getDescription());
    }

    @GetMapping("/{id}")
    public Item getItem(@PathVariable int id) {
        Item item = repository.getItemById(id);
        if (item == null) {
            throw new IllegalArgumentException("Item not found");
        }
        return item;
    }

    // get all
    @GetMapping
    public List<Item> getAll() {
        return repository.getAll();
    }

}

