package com.pcifms.citizen.repository;
import com.pcifms.citizen.model.FIR;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;
public interface FIRRepository extends MongoRepository<FIR, String> {
    List<FIR> findByCitizenId(String citizenId);
    List<FIR> findByStatus(String status);
    List<FIR> findByStationId(String stationId);
    List<FIR> findByAssignedOfficerId(String officerId);
    List<FIR> findByCrimeType(String crimeType);
    Optional<FIR> findByFirNumber(String firNumber);
    List<FIR> findByStatusAndStationId(String status, String stationId);
}
