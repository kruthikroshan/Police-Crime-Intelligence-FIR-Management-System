package com.pcifms.station.controller;

import com.pcifms.station.model.Officer;
import com.pcifms.station.service.StationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/officers")
@RequiredArgsConstructor
@Tag(name = "Officer Management")
@CrossOrigin(origins = "*")
public class OfficerController {
    private final StationService stationService;

    @PostMapping
    @Operation(summary = "Register officer")
    public ResponseEntity<Officer> addOfficer(@RequestBody Officer officer) {
        return ResponseEntity.ok(stationService.saveOfficer(officer));
    }

    @GetMapping
    @Operation(summary = "Get all officers")
    public ResponseEntity<List<Officer>> getAllOfficers() {
        return ResponseEntity.ok(stationService.getAllOfficers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOfficer(@PathVariable String id) {
        return stationService.getOfficerById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/station/{stationId}")
    public ResponseEntity<List<Officer>> getOfficersByStation(@PathVariable String stationId) {
        return ResponseEntity.ok(stationService.getOfficersByStation(stationId));
    }

    @PutMapping("/{id}/location")
    @Operation(summary = "Update officer GPS location")
    public ResponseEntity<Officer> updateLocation(@PathVariable String id, @RequestBody Map<String, Double> body) {
        return ResponseEntity.ok(stationService.updateOfficerLocation(id, body.get("latitude"), body.get("longitude")));
    }

    @PutMapping("/{id}/duty")
    @Operation(summary = "Toggle officer on-duty status")
    public ResponseEntity<Officer> toggleDuty(@PathVariable String id, @RequestBody Map<String, Boolean> body) {
        return ResponseEntity.ok(stationService.toggleDutyStatus(id, body.get("onDuty")));
    }
}
