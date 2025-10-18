package com.example.vetclinic.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/vets")
public class VetController {
    private final Map<Long, String> vets = new HashMap<>();
    private long counter = 1;

    @PostMapping
    public String createVet(@RequestParam String name) {
        vets.put(counter, name);
        return "Vet created with ID: " + counter++;
    }

    @GetMapping
    public Map<Long, String> getAllVets() {
        return vets;
    }

    @GetMapping("/{id}")
    public String getVet(@PathVariable Long id) {
        return vets.getOrDefault(id, "Vet not found");
    }

    @PutMapping("/{id}")
    public String updateVet(@PathVariable Long id, @RequestParam String name) {
        if (vets.containsKey(id)) {
            vets.put(id, name);
            return "Vet updated!";
        }
        return "Vet not found";
    }

    @DeleteMapping("/{id}")
    public String deleteVet(@PathVariable Long id) {
        if (vets.containsKey(id)) {
            vets.remove(id);
            return "Vet deleted!";
        }
        return "Vet not found";
    }
}
