package com.rk.bt3.controller;

import com.rk.bt3.dto.request.ItemRequest;
import com.rk.bt3.dto.response.ItemResponse;
import com.rk.bt3.entity.Item;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/items")
public class ItemController {

    private final List<Item> items = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @GetMapping("/{id}")
    public ResponseEntity<ItemResponse> getItemById(@PathVariable Long id) {
        return items.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .map(item -> new ResponseEntity<>(toResponse(item), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<ItemResponse> createItem(@RequestBody ItemRequest request) {
        Item item = new Item(
                nextId.getAndIncrement(),
                request.getName(),
                request.getPrice()
        );

        items.add(item);

        return new ResponseEntity<>(toResponse(item), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemResponse> updateItem(
            @PathVariable Long id,
            @RequestBody ItemRequest request
    ) {
        Optional<Item> existingItem = items.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();

        if (existingItem.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Item item = existingItem.get();
        item.setName(request.getName());
        item.setPrice(request.getPrice());

        return new ResponseEntity<>(toResponse(item), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        Optional<Item> existingItem = items.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();

        if (existingItem.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        items.remove(existingItem.get());

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    private ItemResponse toResponse(Item item) {
        return new ItemResponse(
                item.getId(),
                item.getName(),
                item.getPrice()
        );
    }
}