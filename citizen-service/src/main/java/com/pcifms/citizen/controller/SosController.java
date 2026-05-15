package com.pcifms.citizen.controller;

import com.pcifms.citizen.model.SosAlert;
import com.pcifms.citizen.service.SosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sos")
@RequiredArgsConstructor
@Tag(name = "SOS Emergency", description = "Emergency SOS alerts")
public class SosController {

    private final SosService sosService;

    @PostMapping("/trigger")
    @PreAuthorize("hasAnyRole('CITIZEN')")
    @Operation(summary = "Trigger SOS emergency alert")
    public ResponseEntity<SosAlert> triggerSOS(@RequestBody SosAlert alert) {
        return ResponseEntity.ok(sosService.triggerSOS(alert));
    }

    @GetMapping("/active")
    @PreAuthorize("hasAnyRole('POLICE_OFFICER','STATION_INSPECTOR','SP_DCP','SYSTEM_ADMIN')")
    @Operation(summary = "Get all active SOS alerts")
    public ResponseEntity<List<SosAlert>> getActiveAlerts() {
        return ResponseEntity.ok(sosService.getActiveAlerts());
    }

    @GetMapping("/station/{stationId}")
    @PreAuthorize("hasAnyRole('POLICE_OFFICER','STATION_INSPECTOR','SP_DCP')")
    @Operation(summary = "Get SOS alerts for a station")
    public ResponseEntity<List<SosAlert>> getAlertsByStation(@PathVariable String stationId) {
        return ResponseEntity.ok(sosService.getAlertsByStation(stationId));
    }

    @GetMapping("/citizen/{citizenId}")
    @PreAuthorize("hasAnyRole('CITIZEN','STATION_INSPECTOR','SP_DCP')")
    @Operation(summary = "Get SOS history for a citizen")
    public ResponseEntity<List<SosAlert>> getAlertsByCitizen(@PathVariable String citizenId) {
        return ResponseEntity.ok(sosService.getAlertsByCitizen(citizenId));
    }

    @PatchMapping("/{alertId}/respond")
    @PreAuthorize("hasAnyRole('POLICE_OFFICER','STATION_INSPECTOR')")
    @Operation(summary = "Officer responds to SOS alert")
    public ResponseEntity<SosAlert> respondToSOS(@PathVariable String alertId,
                                                   @RequestParam String officerId,
                                                   @RequestParam String officerName) {
        return ResponseEntity.ok(sosService.updateSOSStatus(
                alertId, SosAlert.SosStatus.OFFICER_DISPATCHED, officerId, officerName, null));
    }

    @PatchMapping("/{alertId}/resolve")
    @PreAuthorize("hasAnyRole('POLICE_OFFICER','STATION_INSPECTOR')")
    @Operation(summary = "Resolve or close SOS alert")
    public ResponseEntity<SosAlert> resolveSOS(@PathVariable String alertId,
                                                @RequestParam String status,
                                                @RequestParam(required = false) String notes) {
        return ResponseEntity.ok(sosService.updateSOSStatus(
                alertId, SosAlert.SosStatus.valueOf(status), null, null, notes));
    }
}
