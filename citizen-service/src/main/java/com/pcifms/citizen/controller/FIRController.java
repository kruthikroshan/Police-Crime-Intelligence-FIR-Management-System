package com.pcifms.citizen.controller;

import com.pcifms.citizen.model.FIR;
import com.pcifms.citizen.service.FIRService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/firs")
@RequiredArgsConstructor
@Tag(name = "FIR Management", description = "File and manage FIRs")
@CrossOrigin(origins = "*")
public class FIRController {

    private final FIRService firService;

    @PostMapping
    @Operation(summary = "File a new FIR")
    public ResponseEntity<FIR> fileFIR(@RequestBody FIR fir) {
        return ResponseEntity.ok(firService.fileFIR(fir));
    }

    @GetMapping
    @Operation(summary = "Get all FIRs (Admin/SP/SI)")
    public ResponseEntity<List<FIR>> getAllFIRs() {
        return ResponseEntity.ok(firService.getAllFIRs());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get FIR by ID")
    public ResponseEntity<?> getFIRById(@PathVariable String id) {
        return firService.getFIRById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/number/{firNumber}")
    @Operation(summary = "Get FIR by FIR number (citizen tracking)")
    public ResponseEntity<?> getFIRByNumber(@PathVariable String firNumber) {
        return firService.getFIRByNumber(firNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/citizen/{citizenId}")
    @Operation(summary = "Get all FIRs by citizen")
    public ResponseEntity<List<FIR>> getFIRsByCitizen(@PathVariable String citizenId) {
        return ResponseEntity.ok(firService.getFIRsByCitizen(citizenId));
    }

    @GetMapping("/station/{stationId}")
    @Operation(summary = "Get FIRs by station")
    public ResponseEntity<List<FIR>> getFIRsByStation(@PathVariable String stationId) {
        return ResponseEntity.ok(firService.getFIRsByStation(stationId));
    }

    @GetMapping("/officer/{officerId}")
    @Operation(summary = "Get FIRs assigned to officer")
    public ResponseEntity<List<FIR>> getFIRsByOfficer(@PathVariable String officerId) {
        return ResponseEntity.ok(firService.getFIRsByOfficer(officerId));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get FIRs by status")
    public ResponseEntity<List<FIR>> getFIRsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(firService.getFIRsByStatus(status));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update FIR status (SI/Officer)")
    public ResponseEntity<FIR> updateStatus(@PathVariable String id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(firService.updateFIRStatus(id, body.get("status"), body.get("note")));
    }

    @PutMapping("/{id}/assign")
    @Operation(summary = "Assign officer to FIR (SI)")
    public ResponseEntity<FIR> assignOfficer(@PathVariable String id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(firService.assignOfficer(id, body.get("officerId"), body.get("officerName")));
    }

    @PutMapping("/{id}/reject")
    @Operation(summary = "Reject FIR (SI)")
    public ResponseEntity<FIR> rejectFIR(@PathVariable String id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(firService.rejectFIR(id, body.get("reason")));
    }

    @GetMapping("/stats")
    @Operation(summary = "FIR statistics dashboard")
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(Map.of(
            "total", firService.getAllFIRs().size(),
            "filed", firService.countByStatus("FILED"),
            "underInvestigation", firService.countByStatus("UNDER_INVESTIGATION"),
            "closed", firService.countByStatus("CLOSED"),
            "rejected", firService.countByStatus("REJECTED")
        ));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "citizen-service"));
    }
}
