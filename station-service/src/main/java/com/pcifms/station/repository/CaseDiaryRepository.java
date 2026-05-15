package com.pcifms.station.repository;
import com.pcifms.station.model.CaseDiary;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List; import java.util.Optional;
public interface CaseDiaryRepository extends MongoRepository<CaseDiary, String> {
    Optional<CaseDiary> findByFirId(String firId);
    List<CaseDiary> findByOfficerId(String officerId);
}
