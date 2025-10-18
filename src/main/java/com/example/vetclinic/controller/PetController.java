package com.example.vetclinic.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/pets")
public class PetController {
    private final Map<Long, String> pets = new HashMap<>();
    private long counter = 1;

    @PostMapping
    public String createPet(@RequestParam String name) {
        pets.put(counter, name);
        return "Pet created with ID: " + counter++;
    }

    @GetMapping
    public Map<Long, String> getAllPets() {
        return pets;
    }

    @GetMapping("/{id}")
    public String getPet(@PathVariable Long id) {
        return pets.getOrDefault(id, "Pet not found");
    }

    @PutMapping("/{id}")
    public String updatePet(@PathVariable Long id, @RequestParam String name) {
        if (pets.containsKey(id)) {
            pets.put(id, name);
            return "Pet updated!";
        }
        return "Pet not found";
    }

    @DeleteMapping("/{id}")
    public String deletePet(@PathVariable Long id) {
        if (pets.containsKey(id)) {
            pets.remove(id);
            return "Pet deleted!";
        }
        return "Pet not found";
    }
}


