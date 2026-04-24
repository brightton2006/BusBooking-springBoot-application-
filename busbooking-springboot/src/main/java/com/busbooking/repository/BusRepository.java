package com.busbooking.repository;

import com.busbooking.models.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA Repository for Bus entity.
 * Replaces flat file read/write in FileUtil for buses.txt
 */
@Repository
public interface BusRepository extends JpaRepository<Bus, String> {

    // Same logic as original: case-insensitive lookup
    Optional<Bus> findByBusIdIgnoreCase(String busId);

    // Check if bus already exists (duplicate prevention - original logic)
    boolean existsByBusIdIgnoreCase(String busId);
}
