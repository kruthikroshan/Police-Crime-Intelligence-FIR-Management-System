package com.pcifms.citizen.service;

import com.pcifms.citizen.model.SosAlert;
import com.pcifms.citizen.repository.SosAlertRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SosService {

    private final SosAlertRepository sosAlertRepository;

    public SosAlert triggerSOS(SosAlert alert) {
        alert.setStatus(SosAlert.SosStatus.TRIGGERED);
        alert.setTriggeredAt(LocalDateTime.now());
        SosAlert saved = sosAlertRepository.save(alert);
        log.warn("SOS ALERT TRIGGERED! Citizen: {} at [{}, {}]",
                alert.getCitizenName(), alert.getLatitude(), alert.getLongitude());
        // In production: send SMS to trusted contacts, alert nearby stations via Kafka
        return saved;
    }

    public SosAlert updateSOSStatus(String alertId, SosAlert.SosStatus status,
                                     String officerId, String officerName, String notes) {
        SosAlert alert = sosAlertRepository.findById(alertId)
                .orElseThrow(() -> new RuntimeException("SOS alert not found: " + alertId));

        alert.setStatus(status);

        if (officerId != null) {
            alert.setRespondingOfficerId(officerId);
            alert.setRespondingOfficerName(officerName);
            alert.setRespondedAt(LocalDateTime.now());
        }

        if (status == SosAlert.SosStatus.RESOLVED || status == SosAlert.SosStatus.FALSE_ALARM) {
            alert.setResolvedAt(LocalDateTime.now());
            alert.setResolutionNotes(notes);
        }

        return sosAlertRepository.save(alert);
    }

    public List<SosAlert> getActiveAlerts() {
        return sosAlertRepository.findByStatus(SosAlert.SosStatus.TRIGGERED);
    }

    public List<SosAlert> getAlertsByStation(String stationId) {
        return sosAlertRepository.findByNearestStationId(stationId);
    }

    public List<SosAlert> getAlertsByCitizen(String citizenId) {
        return sosAlertRepository.findByCitizenId(citizenId);
    }

    public List<SosAlert> getAllAlerts() {
        return sosAlertRepository.findAll();
    }
}
