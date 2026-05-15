package com.pcifms.station.controller;

import com.pcifms.station.model.*;
import com.pcifms.station.service.StationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/stations")
@RequiredArgsConstructor
@Tag(name = "Station Management")
@CrossOrigin(origins = "*")
public class StationController {
    private final StationService stationService;

    @PostMapping
    @Operation(summary = "Add police station")
    public ResponseEntity<PoliceStation> addStation(@RequestBody PoliceStation station) {
        return ResponseEntity.ok(stationService.saveStation(station));
    }

    @GetMapping
    @Operation(summary = "Get all stations")
    public ResponseEntity<List<PoliceStation>> getAllStations() {
        return ResponseEntity.ok(stationService.getAllStations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStation(@PathVariable String id) {
        return stationService.getStationById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/district/{district}")
    public ResponseEntity<List<PoliceStation>> getByDistrict(@PathVariable String district) {
        return ResponseEntity.ok(stationService.getStationsByDistrict(district));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "station-service"));
    }
}
