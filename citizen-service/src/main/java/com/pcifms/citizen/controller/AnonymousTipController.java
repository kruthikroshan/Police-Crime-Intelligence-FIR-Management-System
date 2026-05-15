package com.pcifms.citizen.controller;

import com.pcifms.citizen.model.AnonymousTip;
import com.pcifms.citizen.service.AnonymousTipService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tips")
@RequiredArgsConstructor
@Tag(name = "Anonymous Tips", description = "Submit anonymous crime tips")
@CrossOrigin(origins = "*")
public class AnonymousTipController {
    private final AnonymousTipService tipService;

    @PostMapping
    @Operation(summary = "Submit an anonymous tip")
    public ResponseEntity<Map<String, String>> submitTip(@RequestBody AnonymousTip tip) {
        AnonymousTip saved = tipService.submitTip(tip);
        return ResponseEntity.ok(Map.of(
            "tipCode", saved.getTipCode(),
            "message", "Tip submitted. Use your tip code to track status.",
            "status", saved.getStatus()
        ));
    }

    @GetMapping("/track/{code}")
    @Operation(summary = "Track anonymous tip by code")
    public ResponseEntity<?> trackTip(@PathVariable String code) {
        return tipService.getTipByCode(code)
                .map(t -> ResponseEntity.ok(Map.of("status", t.getStatus(), "tipCode", t.getTipCode())))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Get all tips (Police only)")
    public ResponseEntity<List<AnonymousTip>> getAllTips() {
        return ResponseEntity.ok(tipService.getAllTips());
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update tip status")
    public ResponseEntity<AnonymousTip> updateStatus(@PathVariable String id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(tipService.updateTipStatus(id, body.get("status")));
    }
}
