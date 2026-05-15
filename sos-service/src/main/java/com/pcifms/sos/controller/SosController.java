package com.pcifms.sos.controller;
import com.pcifms.sos.model.SosAlert;
import com.pcifms.sos.repository.SosAlertRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController @RequestMapping("/api/sos")
@RequiredArgsConstructor @Tag(name = "SOS Emergency System") @CrossOrigin(origins = "*")
public class SosController {
    private final SosAlertRepository repo;
    private static final AtomicLong counter = new AtomicLong(1);

    @PostMapping("/trigger")
    @Operation(summary = "Trigger SOS alert (citizen emergency button)")
    public ResponseEntity<Map<String, Object>> triggerSos(@RequestBody SosAlert alert) {
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        alert.setAlertCode("SOS-" + date + "-" + String.format("%06d", counter.getAndIncrement()));
        alert.setStatus("ACTIVE");
        if (alert.getAlertType() == null) alert.setAlertType("EMERGENCY");
        alert.setTriggeredAt(LocalDateTime.now());
        SosAlert saved = repo.save(alert);
        return ResponseEntity.ok(Map.of(
            "alertCode", saved.getAlertCode(),
            "message", "SOS triggered. Police notified. Stay calm.",
            "status", "ACTIVE",
            "alertId", saved.getId()
        ));
    }

    @GetMapping("/active")
    @Operation(summary = "Get all active SOS alerts (Police dashboard)")
    public ResponseEntity<List<SosAlert>> getActive() { return ResponseEntity.ok(repo.findByStatus("ACTIVE")); }

    @GetMapping public ResponseEntity<List<SosAlert>> getAll() { return ResponseEntity.ok(repo.findAll()); }
    @GetMapping("/citizen/{citizenId}") public ResponseEntity<List<SosAlert>> getByCitizen(@PathVariable String citizenId) { return ResponseEntity.ok(repo.findByCitizenId(citizenId)); }

    @PutMapping("/{id}/respond")
    @Operation(summary = "Officer responds to SOS")
    public ResponseEntity<SosAlert> respond(@PathVariable String id, @RequestBody Map<String, String> body) {
        SosAlert alert = repo.findById(id).orElseThrow();
        alert.setStatus("RESPONDED");
        alert.setRespondingOfficerId(body.get("officerId"));
        alert.setRespondingOfficerName(body.get("officerName"));
        alert.setRespondedAt(LocalDateTime.now());
        alert.setResponseTimeSeconds(java.time.Duration.between(alert.getTriggeredAt(), LocalDateTime.now()).getSeconds());
        return ResponseEntity.ok(repo.save(alert));
    }

    @PutMapping("/{id}/resolve")
    @Operation(summary = "Resolve SOS alert")
    public ResponseEntity<SosAlert> resolve(@PathVariable String id, @RequestBody Map<String, String> body) {
        SosAlert alert = repo.findById(id).orElseThrow();
        alert.setStatus("RESOLVED");
        alert.setResolution(body.get("resolution"));
        alert.setResolvedAt(LocalDateTime.now());
        return ResponseEntity.ok(repo.save(alert));
    }

    @GetMapping("/stats")
    @Operation(summary = "SOS statistics")
    public ResponseEntity<Map<String, Object>> getStats() {
        List<SosAlert> all = repo.findAll();
        double avgResponse = all.stream().filter(a -> a.getResponseTimeSeconds() > 0)
            .mapToLong(SosAlert::getResponseTimeSeconds).average().orElse(0);
        return ResponseEntity.ok(Map.of(
            "total", all.size(),
            "active", all.stream().filter(a -> "ACTIVE".equals(a.getStatus())).count(),
            "resolved", all.stream().filter(a -> "RESOLVED".equals(a.getStatus())).count(),
            "avgResponseSeconds", avgResponse
        ));
    }

    @GetMapping("/health") public ResponseEntity<Map<String, String>> health() { return ResponseEntity.ok(Map.of("status", "UP", "service", "sos-service")); }
}
