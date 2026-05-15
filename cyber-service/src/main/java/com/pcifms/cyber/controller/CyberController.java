package com.pcifms.cyber.controller;
import com.pcifms.cyber.model.CyberComplaint;
import com.pcifms.cyber.repository.CyberComplaintRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController @RequestMapping("/api/cyber")
@RequiredArgsConstructor @Tag(name = "Cyber Crime Cell") @CrossOrigin(origins = "*")
public class CyberController {
    private final CyberComplaintRepository repo;
    private static final AtomicLong counter = new AtomicLong(1);

    @PostMapping("/complaints")
    @Operation(summary = "File cyber crime complaint")
    public ResponseEntity<CyberComplaint> fileComplaint(@RequestBody CyberComplaint complaint) {
        complaint.setComplaintNumber("CYBER-" + LocalDateTime.now().getYear() + "-" + String.format("%05d", counter.getAndIncrement()));
        complaint.setStatus("FILED");
        complaint.setPriority(calcPriority(complaint));
        complaint.getUpdateHistory().add("Complaint filed on " + LocalDateTime.now());
        return ResponseEntity.ok(repo.save(complaint));
    }

    @GetMapping("/complaints") public ResponseEntity<List<CyberComplaint>> getAll() { return ResponseEntity.ok(repo.findAll()); }
    @GetMapping("/complaints/{id}") public ResponseEntity<?> getById(@PathVariable String id) { return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @GetMapping("/complaints/citizen/{citizenId}") public ResponseEntity<List<CyberComplaint>> getByCitizen(@PathVariable String citizenId) { return ResponseEntity.ok(repo.findByCitizenId(citizenId)); }
    @GetMapping("/complaints/status/{status}") public ResponseEntity<List<CyberComplaint>> getByStatus(@PathVariable String status) { return ResponseEntity.ok(repo.findByStatus(status)); }
    @GetMapping("/complaints/type/{type}") public ResponseEntity<List<CyberComplaint>> getByType(@PathVariable String type) { return ResponseEntity.ok(repo.findByCrimeType(type)); }

    @PutMapping("/complaints/{id}/status")
    @Operation(summary = "Update complaint status")
    public ResponseEntity<CyberComplaint> updateStatus(@PathVariable String id, @RequestBody Map<String, String> body) {
        CyberComplaint c = repo.findById(id).orElseThrow();
        c.setStatus(body.get("status"));
        c.setUpdatedAt(LocalDateTime.now());
        c.getUpdateHistory().add("[" + LocalDateTime.now() + "] " + body.get("note"));
        return ResponseEntity.ok(repo.save(c));
    }

    @PutMapping("/complaints/{id}/assign")
    @Operation(summary = "Assign to cyber officer")
    public ResponseEntity<CyberComplaint> assign(@PathVariable String id, @RequestBody Map<String, String> body) {
        CyberComplaint c = repo.findById(id).orElseThrow();
        c.setAssignedOfficerId(body.get("officerId"));
        c.setStatus("UNDER_INVESTIGATION");
        c.getUpdateHistory().add("[" + LocalDateTime.now() + "] Assigned to officer: " + body.get("officerId"));
        return ResponseEntity.ok(repo.save(c));
    }

    @GetMapping("/stats")
    @Operation(summary = "Cyber crime statistics")
    public ResponseEntity<Map<String, Object>> getStats() {
        List<CyberComplaint> all = repo.findAll();
        Map<String, Long> byType = all.stream().collect(Collectors.groupingBy(c -> c.getCrimeType() != null ? c.getCrimeType() : "OTHER", Collectors.counting()));
        double totalLoss = all.stream().mapToDouble(CyberComplaint::getAmountLost).sum();
        return ResponseEntity.ok(Map.of("total", all.size(), "byType", byType, "totalAmountLost", totalLoss,
            "filed", all.stream().filter(c -> "FILED".equals(c.getStatus())).count(),
            "resolved", all.stream().filter(c -> "RESOLVED".equals(c.getStatus())).count()));
    }

    private String calcPriority(CyberComplaint c) {
        if (c.getAmountLost() > 100000) return "HIGH";
        if ("RANSOMWARE".equals(c.getCrimeType()) || "SEXTORTION".equals(c.getCrimeType())) return "HIGH";
        if (c.getAmountLost() > 10000) return "MEDIUM";
        return "LOW";
    }

    @GetMapping("/health") public ResponseEntity<Map<String, String>> health() { return ResponseEntity.ok(Map.of("status", "UP", "service", "cyber-service")); }
}
