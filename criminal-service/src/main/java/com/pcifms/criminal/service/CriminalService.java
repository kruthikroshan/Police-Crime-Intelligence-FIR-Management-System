package com.pcifms.criminal.service;
import com.pcifms.criminal.model.Criminal;
import com.pcifms.criminal.repository.CriminalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service @RequiredArgsConstructor
public class CriminalService {
    private final CriminalRepository criminalRepository;
    private static final AtomicLong counter = new AtomicLong(1);

    public Criminal saveCriminal(Criminal criminal) {
        if (criminal.getCriminalId() == null) {
            criminal.setCriminalId("PCF-CRIM-" + String.format("%05d", counter.getAndIncrement()));
        }
        criminal.setUpdatedAt(LocalDateTime.now());
        return criminalRepository.save(criminal);
    }

    public List<Criminal> searchByName(String name) { return criminalRepository.findByNameContaining(name); }
    public List<Criminal> searchByAlias(String alias) { return criminalRepository.findByAliasContaining(alias); }
    public List<Criminal> searchByPlate(String plate) { return criminalRepository.findByVehiclePlate(plate); }
    public List<Criminal> getByStatus(String status) { return criminalRepository.findByStatus(status); }
    public List<Criminal> getWanted() { return criminalRepository.findByWantedStatus("NATIONAL"); }
    public List<Criminal> getAllCriminals() { return criminalRepository.findAll(); }
    public Optional<Criminal> getCriminalById(String id) { return criminalRepository.findById(id); }

    public Criminal updateStatus(String id, String status) {
        Criminal c = criminalRepository.findById(id).orElseThrow();
        c.setStatus(status);
        c.setUpdatedAt(LocalDateTime.now());
        return criminalRepository.save(c);
    }

    public Criminal addCrimeToHistory(String id, String firNumber) {
        Criminal c = criminalRepository.findById(id).orElseThrow();
        c.getCrimeHistory().add(firNumber);
        c.setUpdatedAt(LocalDateTime.now());
        return criminalRepository.save(c);
    }
}
