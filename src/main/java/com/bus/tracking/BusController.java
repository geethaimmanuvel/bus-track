package com.bus.tracking;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class BusController {

    @Autowired
    private BusRepository busRepository;

    private static final Map<String, String> DRIVER_DB = new HashMap<>();
    static {
        for (int i = 1; i <= 10; i++) { DRIVER_DB.put("b" + i, "pass" + i); }
    }

    @PostMapping("/driver/login")
    public Map<String, Object> driverLogin(@RequestParam String busId, @RequestParam String password) {
        Map<String, Object> resp = new HashMap<>();
        String validPass = DRIVER_DB.get(busId.toLowerCase());
        if (validPass != null && validPass.equals(password)) {
            resp.put("success", true);
            resp.put("busId", busId);
        } else {
            resp.put("success", false);
            resp.put("message", "Invalid Bus ID or Password");
        }
        return resp;
    }

    @PostMapping("/update")
    public String update(@RequestParam String phone, @RequestParam String busId, @RequestParam String location) {
        Bus bus = busRepository.findById(phone).orElse(new Bus());
        bus.setPhoneNumber(phone);
        bus.setBusId(busId);
        bus.setLocation(location);
        bus.setLastUpdated(LocalDateTime.now());
        busRepository.save(bus);
        return "Updated";
    }

    @PostMapping("/stop")
    public String stopBus(@RequestParam String busId) {
        // When stopping, we set the update time to long ago so it's not 'Active'
        List<Bus> buses = busRepository.findByBusIdOrderByLastUpdatedDesc(busId);
        if (!buses.isEmpty()) {
            Bus b = buses.get(0);
            b.setLastUpdated(LocalDateTime.now().minusHours(1));
            busRepository.save(b);
        }
        return "Stopped";
    }

    @GetMapping("/track/{busId}")
    public List<Bus> track(@PathVariable String busId) {
        return busRepository.findByBusIdOrderByLastUpdatedDesc(busId);
    }

    @GetMapping("/management/stats")
    public Map<String, Object> getStats(@RequestParam String user, @RequestParam String pass) {
        if (!"admin".equals(user) || !"1234".equals(pass)) throw new RuntimeException("Denied");

        List<Bus> all = busRepository.findAll();
        // A bus is active only if it updated in the last 2 minutes
        LocalDateTime activeLimit = LocalDateTime.now().minusMinutes(2);

        long activeCount = all.stream().filter(b -> b.getLastUpdated().isAfter(activeLimit)).count();

        Map<String, Object> stats = new HashMap<>();
        stats.put("active", activeCount);
        stats.put("rest", all.size() - activeCount);
        stats.put("list", all);
        return stats;
    }
}
