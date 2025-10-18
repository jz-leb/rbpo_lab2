package com.example.vetclinic.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/treatments")
public class TreatmentController {
    private final Map<Long, String> treatments = new HashMap<>();
    private long counter = 1;

    @PostMapping
    public String createTreatment(@RequestParam String details) {
        treatments.put(counter, details);
        return "Treatment created with ID: " + counter++;
    }

    @GetMapping
    public Map<Long, String> getAllTreatments() {
        return treatments;
    }

    @GetMapping("/{id}")
    public String getTreatment(@PathVariable Long id) {
        return treatments.getOrDefault(id, "Treatment not found");
    }

    @PutMapping("/{id}")
    public String updateTreatment(@PathVariable Long id, @RequestParam String details) {
        if (treatments.containsKey(id)) {
            treatments.put(id, details);
            return "Treatment updated!";
        }
        return "Treatment not found";
    }

    @DeleteMapping("/{id}")
    public String deleteTreatment(@PathVariable Long id) {
        if (treatments.containsKey(id)) {
            treatments.remove(id);
            return "Treatment deleted!";
        }
        return "Treatment not found";
    }
}
