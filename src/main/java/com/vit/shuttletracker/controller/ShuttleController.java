package com.vit.shuttletracker.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vit.shuttletracker.model.Shuttle;
import com.vit.shuttletracker.service.ShuttleService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/shuttles")
public class ShuttleController {

    private final ShuttleService shuttleService;

    public ShuttleController(ShuttleService shuttleService) {
        this.shuttleService = shuttleService;
    }

    // ✅ Add shuttle with validation
    @PostMapping
    public Shuttle addShuttle(@RequestBody Shuttle shuttle) {

        if (shuttle.getOccupancy() > shuttle.getCapacity()) {
            throw new RuntimeException("❌ Occupancy cannot exceed capacity");
        }

        if (shuttle.getOccupancy() < 0) {
            throw new RuntimeException("❌ Occupancy cannot be negative");
        }

        return shuttleService.addShuttle(shuttle);
    }

    // ✅ Get all shuttles
    @GetMapping
    public List<Shuttle> getAllShuttles() {
        return shuttleService.getAllShuttles();
    }

    // ✅ Get shuttle by ID
    @GetMapping("/{id}")
    public Shuttle getShuttleById(@PathVariable Long id) {
        return shuttleService.getShuttleById(id);
    }

    // ✅ Update shuttle with validation (IMPORTANT FIX)
    @PutMapping("/{id}")
    public Shuttle updateShuttle(@PathVariable Long id, @RequestBody Shuttle shuttle) {

        // 🔥 VALIDATION
        if (shuttle.getOccupancy() > shuttle.getCapacity()) {
            throw new RuntimeException("❌ Occupancy cannot exceed capacity");
        }

        if (shuttle.getOccupancy() < 0) {
            throw new RuntimeException("❌ Occupancy cannot be negative");
        }

        return shuttleService.updateShuttle(id, shuttle);
    }

    // ✅ Delete shuttle
    @DeleteMapping("/{id}")
    public String deleteShuttle(@PathVariable Long id) {
        return shuttleService.deleteShuttle(id);
    }

    // ✅ Get only location (for tracking)
    @GetMapping("/{id}/location")
    public Map<String, Double> getShuttleLocation(@PathVariable Long id) {
        Shuttle shuttle = shuttleService.getShuttleById(id);

        Map<String, Double> location = new HashMap<>();
        location.put("latitude", shuttle.getLatitude());
        location.put("longitude", shuttle.getLongitude());

        return location;
    }
}