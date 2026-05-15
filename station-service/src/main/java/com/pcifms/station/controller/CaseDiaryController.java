package com.pcifms.station.controller;

import com.pcifms.station.model.CaseDiary;
import com.pcifms.station.model.Evidence;
import com.pcifms.station.service.StationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/cases")
@RequiredArgsConstructor
@Tag(name = "Case Diary & Evidence")
@CrossOrigin(origins = "*")
public class CaseDiaryController {
    private final StationService stationService;

    @PostMapping("/diary/{firId}/entry")
    @Operation(summary = "Add entry to case diary")
    public ResponseEntity<CaseDiary> addDiaryEntry(@PathVariable String firId,
            @RequestBody CaseDiary.DiaryEntry entry) {
        return ResponseEntity.ok(stationService.addDiaryEntry(firId, entry));
    }

    @GetMapping("/diary/{firId}")
    @Operation(summary = "Get case diary for FIR")
    public ResponseEntity<?> getCaseDiary(@PathVariable String firId) {
        return stationService.getCaseDiaryByFirId(firId).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/diary/officer/{officerId}")
    public ResponseEntity<List<CaseDiary>> getDiariesByOfficer(@PathVariable String officerId) {
        return ResponseEntity.ok(stationService.getCaseDiariesByOfficer(officerId));
    }

    @PostMapping("/evidence")
    @Operation(summary = "Log new evidence")
    public ResponseEntity<Evidence> logEvidence(@RequestBody Evidence evidence) {
        return ResponseEntity.ok(stationService.saveEvidence(evidence));
    }

    @GetMapping("/evidence/{firId}")
    @Operation(summary = "Get evidence for FIR")
    public ResponseEntity<List<Evidence>> getEvidence(@PathVariable String firId) {
        return ResponseEntity.ok(stationService.getEvidenceByFirId(firId));
    }

    @PutMapping("/evidence/{id}/transfer")
    @Operation(summary = "Transfer evidence custody")
    public ResponseEntity<Evidence> transferEvidence(@PathVariable String id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(stationService.transferEvidence(id, body.get("newLocation"), body.get("transferredBy")));
    }
}
