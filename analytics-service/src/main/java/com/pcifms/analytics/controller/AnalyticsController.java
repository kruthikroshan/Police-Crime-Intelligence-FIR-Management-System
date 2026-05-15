package com.pcifms.analytics.controller;
import com.pcifms.analytics.model.CrimeEvent;
import com.pcifms.analytics.repository.CrimeEventRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController @RequestMapping("/api/analytics")
@RequiredArgsConstructor @Tag(name = "Crime Analytics & Heatmap") @CrossOrigin(origins = "*")
public class AnalyticsController {
    private final CrimeEventRepository repo;

    @PostMapping("/events")
    @Operation(summary = "Record a crime event")
    public ResponseEntity<CrimeEvent> addEvent(@RequestBody CrimeEvent event) {
        return ResponseEntity.ok(repo.save(event));
    }

    @GetMapping("/events")
    @Operation(summary = "Get all crime events")
    public ResponseEntity<List<CrimeEvent>> getAllEvents() { return ResponseEntity.ok(repo.findAll()); }

    @GetMapping("/events/district/{district}")
    public ResponseEntity<List<CrimeEvent>> getByDistrict(@PathVariable String district) {
        return ResponseEntity.ok(repo.findByDistrict(district));
    }

    @GetMapping("/hotspots")
    @Operation(summary = "Get crime hotspot summary by area")
    public ResponseEntity<Map<String, Long>> getHotspots() {
        Map<String, Long> hotspots = repo.findAll().stream()
            .collect(Collectors.groupingBy(e -> e.getArea() != null ? e.getArea() : "Unknown", Collectors.counting()));
        return ResponseEntity.ok(hotspots);
    }

    @GetMapping("/summary")
    @Operation(summary = "Crime summary by type")
    public ResponseEntity<Map<String, Object>> getSummary() {
        List<CrimeEvent> all = repo.findAll();
        Map<String, Long> byType = all.stream().collect(Collectors.groupingBy(e -> e.getCrimeType() != null ? e.getCrimeType() : "UNKNOWN", Collectors.counting()));
        Map<String, Long> byDistrict = all.stream().collect(Collectors.groupingBy(e -> e.getDistrict() != null ? e.getDistrict() : "UNKNOWN", Collectors.counting()));
        return ResponseEntity.ok(Map.of(
            "total", all.size(),
            "byType", byType,
            "byDistrict", byDistrict,
            "resolved", all.stream().filter(CrimeEvent::isResolved).count(),
            "pending", all.stream().filter(e -> !e.isResolved()).count()
        ));
    }

    @GetMapping("/heatmap")
    @Operation(summary = "Get GPS coordinates for heatmap rendering")
    public ResponseEntity<List<Map<String, Object>>> getHeatmapData() {
        List<Map<String, Object>> data = repo.findAll().stream()
            .filter(e -> e.getLatitude() != 0 && e.getLongitude() != 0)
            .map(e -> Map.of("lat", (Object)e.getLatitude(), "lng", e.getLongitude(), "type", e.getCrimeType() != null ? e.getCrimeType() : "UNKNOWN", "area", e.getArea() != null ? e.getArea() : ""))
            .collect(java.util.stream.Collectors.toList());
        return ResponseEntity.ok(data);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() { return ResponseEntity.ok(Map.of("status", "UP", "service", "analytics-service")); }
}
