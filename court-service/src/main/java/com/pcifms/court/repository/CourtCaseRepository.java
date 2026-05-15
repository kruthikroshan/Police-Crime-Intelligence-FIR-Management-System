package com.pcifms.court.repository;
import com.pcifms.court.model.CourtCase;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.*; import java.util.List;
public interface CourtCaseRepository extends MongoRepository<CourtCase, String> {
    Optional<CourtCase> findByFirId(String firId);
    List<CourtCase> findByStatus(String status);
    Optional<CourtCase> findByCaseNumber(String caseNumber);
}
