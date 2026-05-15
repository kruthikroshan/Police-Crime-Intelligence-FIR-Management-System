package com.pcifms.analytics.repository;
import com.pcifms.analytics.model.CrimeEvent;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
public interface CrimeEventRepository extends MongoRepository<CrimeEvent, String> {
    List<CrimeEvent> findByDistrict(String district);
    List<CrimeEvent> findByCrimeType(String crimeType);
    List<CrimeEvent> findByResolved(boolean resolved);
    List<CrimeEvent> findByArea(String area);
}
