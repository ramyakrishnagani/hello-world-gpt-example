package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class SampleController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }

    @PostMapping("/echo")
    public Map<String, Object> echo(@RequestBody Map<String, Object> payload) {
        return payload;
    }

    // Simple in-memory store for items
    private final ConcurrentHashMap<Long, Map<String, Object>> store = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @GetMapping("/items")
    public List<Map<String, Object>> listItems() {
        return store.values().stream().collect(Collectors.toList());
    }

    @GetMapping("/items/{id}")
    public Map<String, Object> getItem(@org.springframework.web.bind.annotation.PathVariable Long id) {
        Map<String, Object> item = store.get(id);
        if (item == null) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND);
        }
        return item;
    }

    @PostMapping("/items")
    public org.springframework.http.ResponseEntity<Map<String, Object>> createItem(@RequestBody Map<String, Object> payload) {
        long id = idCounter.getAndIncrement();
        payload.put("id", id);
        store.put(id, payload);
        return org.springframework.http.ResponseEntity.status(org.springframework.http.HttpStatus.CREATED).body(payload);
    }

    @PutMapping("/items/{id}")
    public Map<String, Object> updateItem(@org.springframework.web.bind.annotation.PathVariable Long id, @RequestBody Map<String, Object> payload) {
        if (!store.containsKey(id)) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND);
        }
        payload.put("id", id);
        store.put(id, payload);
        return payload;
    }
}
