package com.busbooking.services;

import com.busbooking.exception.BusNotFoundException;
import com.busbooking.exception.DuplicateBusException;
import com.busbooking.models.Bus;
import com.busbooking.repository.BusRepository;
import com.busbooking.utils.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * BusService - same logic as original BusService.java.
 * Now uses JPA (SQLite) instead of FileUtil (buses.txt).
 */
@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

    /**
     * Add Bus - same logic: duplicate check + validation, then save.
     */
    public Bus addBus(String busId, int seats) {
        if (!Validator.isNotEmpty(busId)) {
            throw new IllegalArgumentException("Bus ID cannot be empty!");
        }
        busId = busId.trim().toUpperCase();
        if (!Validator.isValidBusId(busId)) {
            throw new IllegalArgumentException("Invalid Bus ID format. Use format: BUS101");
        }
        if (seats <= 0) {
            throw new IllegalArgumentException("Invalid seat count!");
        }
        // Duplicate check - same as original
        if (busRepository.existsByBusIdIgnoreCase(busId)) {
            throw new DuplicateBusException(busId);
        }
        return busRepository.save(new Bus(busId, seats));
    }

    /**
     * Get all buses - same as original getAllBuses(), always fresh from DB.
     */
    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    /**
     * Get bus by ID - same as original getBusById(), case-insensitive.
     */
    public Bus getBusById(String busId) {
        return busRepository.findByBusIdIgnoreCase(busId)
                .orElseThrow(() -> new BusNotFoundException(busId));
    }
}
