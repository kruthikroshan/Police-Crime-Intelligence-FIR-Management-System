package com.pcifms.court.controller;
import com.pcifms.court.model.CourtCase;
import com.pcifms.court.repository.CourtCaseRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController @RequestMapping("/api/courts")
@RequiredArgsConstructor @Tag(name = "Court Case Management") @CrossOrigin(origins = "*")
public class CourtController {
    private final CourtCaseRepository repo;
    private static final AtomicLong counter = new AtomicLong(1);

    @PostMapping("/cases")
    @Operation(summary = "File new court case (from chargesheet)")
    public ResponseEntity<CourtCase> fileCase(@RequestBody CourtCase c) {
        c.setCaseNumber("CC-" + LocalDateTime.now().getYear() + "-" + String.format("%05d", counter.getAndIncrement()));
        c.setStatus("FILED");
        c.getUpdateHistory().add("Case filed on " + LocalDateTime.now());
        return ResponseEntity.ok(repo.save(c));
    }

    @GetMapping("/cases") public ResponseEntity<List<CourtCase>> getAll() { return ResponseEntity.ok(repo.findAll()); }
    @GetMapping("/cases/{id}") public ResponseEntity<?> getById(@PathVariable String id) { return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @GetMapping("/cases/fir/{firId}") public ResponseEntity<?> getByFirId(@PathVariable String firId) { return repo.findByFirId(firId).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @GetMapping("/cases/status/{status}") public ResponseEntity<List<CourtCase>> getByStatus(@PathVariable String status) { return ResponseEntity.ok(repo.findByStatus(status)); }

    @PutMapping("/cases/{id}/hearing")
    @Operation(summary = "Add hearing date")
    public ResponseEntity<CourtCase> addHearing(@PathVariable String id, @RequestBody Map<String, String> body) {
        CourtCase c = repo.findById(id).orElseThrow();
        c.getHearingDates().add(body.get("date"));
        c.setNextHearingDate(body.get("date"));
        c.setStatus("HEARING");
        c.getUpdateHistory().add("[" + LocalDateTime.now() + "] Hearing scheduled: " + body.get("date"));
        c.setUpdatedAt(LocalDateTime.now());
        return ResponseEntity.ok(repo.save(c));
    }

    @PutMapping("/cases/{id}/judgment")
    @Operation(summary = "Record judgment")
    public ResponseEntity<CourtCase> recordJudgment(@PathVariable String id, @RequestBody Map<String, String> body) {
        CourtCase c = repo.findById(id).orElseThrow();
        c.setJudgment(body.get("judgment"));
        c.setSentence(body.get("sentence"));
        c.setStatus(body.get("status")); // CONVICTED / ACQUITTED / DISCHARGED
        c.getUpdateHistory().add("[" + LocalDateTime.now() + "] Judgment: " + body.get("judgment"));
        c.setUpdatedAt(LocalDateTime.now());
        return ResponseEntity.ok(repo.save(c));
    }

    @GetMapping("/health") public ResponseEntity<Map<String, String>> health() { return ResponseEntity.ok(Map.of("status", "UP", "service", "court-service")); }
}
