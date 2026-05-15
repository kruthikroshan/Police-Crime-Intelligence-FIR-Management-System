package com.pcifms.citizen.repository;
import com.pcifms.citizen.model.Citizen;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
public interface CitizenRepository extends MongoRepository<Citizen, String> {
    Optional<Citizen> findByUserId(String userId);
    Optional<Citizen> findByEmail(String email);
    Optional<Citizen> findByPhone(String phone);
}
