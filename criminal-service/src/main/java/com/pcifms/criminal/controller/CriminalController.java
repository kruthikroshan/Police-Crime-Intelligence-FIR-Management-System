package com.pcifms.criminal.controller;
import com.pcifms.criminal.model.Criminal;
import com.pcifms.criminal.service.CriminalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/criminals")
@RequiredArgsConstructor @Tag(name = "Criminal Database") @CrossOrigin(origins = "*")
public class CriminalController {
    private final CriminalService criminalService;

    @PostMapping public ResponseEntity<Criminal> addCriminal(@RequestBody Criminal c) { return ResponseEntity.ok(criminalService.saveCriminal(c)); }
    @GetMapping public ResponseEntity<List<Criminal>> getAll() { return ResponseEntity.ok(criminalService.getAllCriminals()); }
    @GetMapping("/{id}") public ResponseEntity<?> getById(@PathVariable String id) { return criminalService.getCriminalById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @GetMapping("/search/name/{name}") @Operation(summary = "Search criminal by name") public ResponseEntity<List<Criminal>> searchByName(@PathVariable String name) { return ResponseEntity.ok(criminalService.searchByName(name)); }
    @GetMapping("/search/alias/{alias}") public ResponseEntity<List<Criminal>> searchByAlias(@PathVariable String alias) { return ResponseEntity.ok(criminalService.searchByAlias(alias)); }
    @GetMapping("/search/plate/{plate}") @Operation(summary = "Search by vehicle plate") public ResponseEntity<List<Criminal>> searchByPlate(@PathVariable String plate) { return ResponseEntity.ok(criminalService.searchByPlate(plate)); }
    @GetMapping("/wanted") @Operation(summary = "Get national wanted list") public ResponseEntity<List<Criminal>> getWanted() { return ResponseEntity.ok(criminalService.getWanted()); }
    @GetMapping("/status/{status}") public ResponseEntity<List<Criminal>> getByStatus(@PathVariable String status) { return ResponseEntity.ok(criminalService.getByStatus(status)); }
    @PutMapping("/{id}/status") public ResponseEntity<Criminal> updateStatus(@PathVariable String id, @RequestBody Map<String, String> body) { return ResponseEntity.ok(criminalService.updateStatus(id, body.get("status"))); }
    @PutMapping("/{id}/crime/{firNumber}") @Operation(summary = "Add FIR to criminal history") public ResponseEntity<Criminal> addCrime(@PathVariable String id, @PathVariable String firNumber) { return ResponseEntity.ok(criminalService.addCrimeToHistory(id, firNumber)); }
    @GetMapping("/health") public ResponseEntity<Map<String, String>> health() { return ResponseEntity.ok(Map.of("status", "UP", "service", "criminal-service")); }
}
