package com.pcifms.jail.repository;
import com.pcifms.jail.model.Inmate;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.*; import java.util.List;
public interface InmateRepository extends MongoRepository<Inmate, String> {
    List<Inmate> findByStatus(String status);
    List<Inmate> findByJailName(String jailName);
    Optional<Inmate> findByInmateNumber(String inmateNumber);
    List<Inmate> findByParoleEligible(boolean eligible);
}
