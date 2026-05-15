package com.pcifms.cyber.repository;
import com.pcifms.cyber.model.CyberComplaint;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.*; import java.util.List;
public interface CyberComplaintRepository extends MongoRepository<CyberComplaint, String> {
    List<CyberComplaint> findByStatus(String status);
    List<CyberComplaint> findByCrimeType(String crimeType);
    List<CyberComplaint> findByCitizenId(String citizenId);
    List<CyberComplaint> findByAssignedOfficerId(String officerId);
}
