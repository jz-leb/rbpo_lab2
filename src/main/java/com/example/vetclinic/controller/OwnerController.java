package com.example.vetclinic.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/owners")
public class OwnerController {
    private final Map<Long, String> owners = new HashMap<>();
    private long counter = 1;

    @PostMapping
    public String createOwner(@RequestParam String name) {
        owners.put(counter, name);
        return "Owner created with ID: " + counter++;
    }

    @GetMapping
    public Map<Long, String> getAllOwners() {
        return owners;
    }

    @GetMapping("/{id}")
    public String getOwner(@PathVariable Long id) {
        return owners.getOrDefault(id, "Owner not found");
    }

    @PutMapping("/{id}")
    public String updateOwner(@PathVariable Long id, @RequestParam String name) {
        if (owners.containsKey(id)) {
            owners.put(id, name);
            return "Owner updated!";
        }
        return "Owner not found";
    }

    @DeleteMapping("/{id}")
    public String deleteOwner(@PathVariable Long id) {
        if (owners.containsKey(id)) {
            owners.remove(id);
            return "Owner deleted!";
        }
        return "Owner not found";
    }
}
