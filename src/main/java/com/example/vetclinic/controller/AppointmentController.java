package com.example.vetclinic.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    private final Map<Long, String> appointments = new HashMap<>();
    private long counter = 1;

    @PostMapping
    public String createAppointment(@RequestParam String description) {
        appointments.put(counter, description);
        return "Appointment created with ID: " + counter++;
    }

    @GetMapping
    public Map<Long, String> getAllAppointments() {
        return appointments;
    }

    @GetMapping("/{id}")
    public String getAppointment(@PathVariable Long id) {
        return appointments.getOrDefault(id, "Appointment not found");
    }

    @PutMapping("/{id}")
    public String updateAppointment(@PathVariable Long id, @RequestParam String description) {
        if (appointments.containsKey(id)) {
            appointments.put(id, description);
            return "Appointment updated!";
        }
        return "Appointment not found";
    }

    @DeleteMapping("/{id}")
    public String deleteAppointment(@PathVariable Long id) {
        if (appointments.containsKey(id)) {
            appointments.remove(id);
            return "Appointment deleted!";
        }
        return "Appointment not found";
    }
}
