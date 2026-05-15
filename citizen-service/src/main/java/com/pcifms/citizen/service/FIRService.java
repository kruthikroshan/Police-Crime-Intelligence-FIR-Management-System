package com.pcifms.citizen.service;

import com.pcifms.citizen.model.FIR;
import com.pcifms.citizen.repository.FIRRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
public class FIRService {

    private final FIRRepository firRepository;
    private static final AtomicLong counter = new AtomicLong(1);

    public FIR fileFIR(FIR fir) {
        fir.setFirNumber(generateFirNumber());
        fir.setStatus("FILED");
        fir.setPriority(calculatePriority(fir.getCrimeType()));
        fir.getUpdateHistory().add("FIR filed on " + LocalDateTime.now());
        return firRepository.save(fir);
    }

    public List<FIR> getFIRsByCitizen(String citizenId) {
        return firRepository.findByCitizenId(citizenId);
    }

    public List<FIR> getAllFIRs() {
        return firRepository.findAll();
    }

    public List<FIR> getFIRsByStatus(String status) {
        return firRepository.findByStatus(status);
    }

    public List<FIR> getFIRsByStation(String stationId) {
        return firRepository.findByStationId(stationId);
    }

    public List<FIR> getFIRsByOfficer(String officerId) {
        return firRepository.findByAssignedOfficerId(officerId);
    }

    public Optional<FIR> getFIRByNumber(String firNumber) {
        return firRepository.findByFirNumber(firNumber);
    }

    public Optional<FIR> getFIRById(String id) {
        return firRepository.findById(id);
    }

    public FIR updateFIRStatus(String id, String status, String note) {
        FIR fir = firRepository.findById(id).orElseThrow(() -> new RuntimeException("FIR not found"));
        fir.setStatus(status);
        fir.setUpdatedAt(LocalDateTime.now());
        fir.getUpdateHistory().add("[" + LocalDateTime.now() + "] Status changed to " + status + ": " + note);
        return firRepository.save(fir);
    }

    public FIR assignOfficer(String firId, String officerId, String officerName) {
        FIR fir = firRepository.findById(firId).orElseThrow(() -> new RuntimeException("FIR not found"));
        fir.setAssignedOfficerId(officerId);
        fir.setAssignedOfficerName(officerName);
        fir.setStatus("UNDER_INVESTIGATION");
        fir.setUpdatedAt(LocalDateTime.now());
        fir.getUpdateHistory().add("[" + LocalDateTime.now() + "] Assigned to officer: " + officerName);
        return firRepository.save(fir);
    }

    public FIR rejectFIR(String id, String reason) {
        FIR fir = firRepository.findById(id).orElseThrow(() -> new RuntimeException("FIR not found"));
        fir.setStatus("REJECTED");
        fir.setRejectionReason(reason);
        fir.setUpdatedAt(LocalDateTime.now());
        fir.getUpdateHistory().add("[" + LocalDateTime.now() + "] Rejected: " + reason);
        return firRepository.save(fir);
    }

    private String generateFirNumber() {
        String year = String.valueOf(LocalDateTime.now().getYear());
        return "FIR-" + year + "-" + String.format("%05d", counter.getAndIncrement());
    }

    private String calculatePriority(String crimeType) {
        if (crimeType == null) return "MEDIUM";
        return switch (crimeType.toUpperCase()) {
            case "MURDER", "MISSING", "KIDNAPPING", "SEXUAL_ASSAULT" -> "HIGH";
            case "ASSAULT", "ROBBERY", "DOMESTIC_VIOLENCE" -> "MEDIUM";
            default -> "LOW";
        };
    }

    public long countByStatus(String status) {
        return firRepository.findByStatus(status).size();
    }
}
