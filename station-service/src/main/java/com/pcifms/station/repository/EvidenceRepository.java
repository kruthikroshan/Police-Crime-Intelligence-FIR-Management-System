package com.pcifms.station.repository;
import com.pcifms.station.model.Evidence;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
public interface EvidenceRepository extends MongoRepository<Evidence, String> {
    List<Evidence> findByFirId(String firId);
    List<Evidence> findByCourtStatus(String courtStatus);
}
