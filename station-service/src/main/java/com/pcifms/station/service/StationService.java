package com.pcifms.station.service;

import com.pcifms.station.model.*;
import com.pcifms.station.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StationService {
    private final OfficerRepository officerRepository;
    private final PoliceStationRepository stationRepository;
    private final CaseDiaryRepository caseDiaryRepository;
    private final EvidenceRepository evidenceRepository;

    // Officers
    public Officer saveOfficer(Officer officer) { return officerRepository.save(officer); }
    public List<Officer> getAllOfficers() { return officerRepository.findAll(); }
    public List<Officer> getOfficersByStation(String stationId) { return officerRepository.findByStationId(stationId); }
    public Optional<Officer> getOfficerById(String id) { return officerRepository.findById(id); }
    public Optional<Officer> getOfficerByBadge(String badge) { return officerRepository.findByBadgeNumber(badge); }

    public Officer updateOfficerLocation(String id, double lat, double lng) {
        Officer o = officerRepository.findById(id).orElseThrow();
        o.setLatitude(lat); o.setLongitude(lng);
        o.setLastLocationUpdate(LocalDateTime.now());
        return officerRepository.save(o);
    }

    public Officer toggleDutyStatus(String id, boolean onDuty) {
        Officer o = officerRepository.findById(id).orElseThrow();
        o.setOnDuty(onDuty);
        return officerRepository.save(o);
    }

    // Stations
    public PoliceStation saveStation(PoliceStation station) { return stationRepository.save(station); }
    public List<PoliceStation> getAllStations() { return stationRepository.findAll(); }
    public Optional<PoliceStation> getStationById(String id) { return stationRepository.findById(id); }
    public List<PoliceStation> getStationsByDistrict(String district) { return stationRepository.findByDistrict(district); }

    // Case Diary
    public CaseDiary saveCaseDiary(CaseDiary diary) { return caseDiaryRepository.save(diary); }

    public CaseDiary addDiaryEntry(String firId, CaseDiary.DiaryEntry entry) {
        CaseDiary diary = caseDiaryRepository.findByFirId(firId)
                .orElseGet(() -> { CaseDiary d = new CaseDiary(); d.setFirId(firId); return d; });
        diary.getEntries().add(entry);
        diary.setLastUpdated(LocalDateTime.now());
        return caseDiaryRepository.save(diary);
    }

    public Optional<CaseDiary> getCaseDiaryByFirId(String firId) { return caseDiaryRepository.findByFirId(firId); }
    public List<CaseDiary> getCaseDiariesByOfficer(String officerId) { return caseDiaryRepository.findByOfficerId(officerId); }

    // Evidence
    public Evidence saveEvidence(Evidence evidence) {
        evidence.getCustodyChain().add("Collected by " + evidence.getCollectedBy() + " at " + LocalDateTime.now());
        return evidenceRepository.save(evidence);
    }

    public List<Evidence> getEvidenceByFirId(String firId) { return evidenceRepository.findByFirId(firId); }
    public List<Evidence> getAllEvidence() { return evidenceRepository.findAll(); }

    public Evidence transferEvidence(String id, String newLocation, String transferredBy) {
        Evidence ev = evidenceRepository.findById(id).orElseThrow();
        ev.setCurrentLocation(newLocation);
        ev.getCustodyChain().add("Transferred to " + newLocation + " by " + transferredBy + " at " + LocalDateTime.now());
        return evidenceRepository.save(ev);
    }
}
