package com.pcifms.jail.controller;
import com.pcifms.jail.model.Inmate;
import com.pcifms.jail.repository.InmateRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController @RequestMapping("/api/inmates")
@RequiredArgsConstructor @Tag(name = "Jail & Inmate Management") @CrossOrigin(origins = "*")
public class JailController {
    private final InmateRepository repo;
    private static final AtomicLong counter = new AtomicLong(1);

    @PostMapping
    @Operation(summary = "Admit new inmate")
    public ResponseEntity<Inmate> admitInmate(@RequestBody Inmate inmate) {
        inmate.setInmateNumber("JL-" + LocalDateTime.now().getYear() + "-" + String.format("%05d", counter.getAndIncrement()));
        inmate.setStatus("UNDER_TRIAL");
        return ResponseEntity.ok(repo.save(inmate));
    }

    @GetMapping public ResponseEntity<List<Inmate>> getAll() { return ResponseEntity.ok(repo.findAll()); }
    @GetMapping("/{id}") public ResponseEntity<?> getById(@PathVariable String id) { return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @GetMapping("/status/{status}") public ResponseEntity<List<Inmate>> getByStatus(@PathVariable String status) { return ResponseEntity.ok(repo.findByStatus(status)); }
    @GetMapping("/parole-eligible") @Operation(summary = "Get parole eligible inmates") public ResponseEntity<List<Inmate>> getParoleEligible() { return ResponseEntity.ok(repo.findByParoleEligible(true)); }

    @PostMapping("/{id}/visit")
    @Operation(summary = "Log visitor entry")
    public ResponseEntity<Inmate> logVisit(@PathVariable String id, @RequestBody Inmate.VisitLog visitLog) {
        Inmate inmate = repo.findById(id).orElseThrow();
        visitLog.setVisitTime(LocalDateTime.now());
        inmate.getVisitHistory().add(visitLog);
        return ResponseEntity.ok(repo.save(inmate));
    }

    @PutMapping("/{id}/conduct")
    @Operation(summary = "Update conduct score")
    public ResponseEntity<Inmate> updateConduct(@PathVariable String id, @RequestBody Map<String, Object> body) {
        Inmate inmate = repo.findById(id).orElseThrow();
        int change = (int) body.getOrDefault("change", 0);
        inmate.setConductScore(Math.max(0, Math.min(100, inmate.getConductScore() + change)));
        String note = (String) body.getOrDefault("note", "");
        if (change < 0) inmate.getViolations().add(LocalDateTime.now() + ": " + note);
        else inmate.getGoodConductNotes().add(LocalDateTime.now() + ": " + note);
        inmate.setParoleEligible(inmate.getConductScore() >= 80);
        return ResponseEntity.ok(repo.save(inmate));
    }

    @PutMapping("/{id}/release")
    @Operation(summary = "Release inmate")
    public ResponseEntity<Inmate> releaseInmate(@PathVariable String id) {
        Inmate inmate = repo.findById(id).orElseThrow();
        inmate.setStatus("RELEASED");
        inmate.setActualReleaseDate(java.time.LocalDate.now());
        return ResponseEntity.ok(repo.save(inmate));
    }

    @GetMapping("/stats")
    @Operation(summary = "Jail statistics")
    public ResponseEntity<Map<String, Object>> getStats() {
        List<Inmate> all = repo.findAll();
        return ResponseEntity.ok(Map.of(
            "total", all.size(),
            "underTrial", all.stream().filter(i -> "UNDER_TRIAL".equals(i.getStatus())).count(),
            "convicted", all.stream().filter(i -> "CONVICTED".equals(i.getStatus())).count(),
            "paroleEligible", all.stream().filter(Inmate::isParoleEligible).count()
        ));
    }

    @GetMapping("/health") public ResponseEntity<Map<String, String>> health() { return ResponseEntity.ok(Map.of("status", "UP", "service", "jail-service")); }
}
