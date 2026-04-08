package com.bus.tracking;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BusRepository extends JpaRepository<Bus, String> {
    // This finds all entries for a bus and sorts them by the latest time
    List<Bus> findByBusIdOrderByLastUpdatedDesc(String busId);
}
