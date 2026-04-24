package com.busbooking.controller;

import com.busbooking.models.Bus;
import com.busbooking.services.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * BusController - REST endpoints for bus operations.
 * Mirrors original BusService + AdminMenu bus logic.
 */
@RestController
@RequestMapping("/api/buses")
@CrossOrigin(origins = "*")
public class BusController {

    @Autowired
    private BusService busService;

    /**
     * GET /api/buses
     * Returns all buses - same as original displayBuses() / getAllBuses()
     */
    @GetMapping
    public ResponseEntity<List<Bus>> getAllBuses() {
        return ResponseEntity.ok(busService.getAllBuses());
    }

    /**
     * GET /api/buses/{busId}
     * Returns a single bus - same as original getBusById()
     */
    @GetMapping("/{busId}")
    public ResponseEntity<Bus> getBusById(@PathVariable String busId) {
        return ResponseEntity.ok(busService.getBusById(busId));
    }

    /**
     * POST /api/buses
     * Admin: Add a new bus - same as original AdminMenu case 1 + addBus()
     * Body: { "busId": "BUS101", "seats": 40 }
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> addBus(@RequestBody Map<String, Object> body) {
        String busId = (String) body.get("busId");
        int seats = Integer.parseInt(body.get("seats").toString());

        Bus saved = busService.addBus(busId, seats);

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Bus added successfully!",
                "bus",     saved
        ));
    }
}
