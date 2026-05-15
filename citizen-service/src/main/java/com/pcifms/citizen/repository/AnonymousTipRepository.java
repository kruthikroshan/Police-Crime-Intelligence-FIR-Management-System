package com.pcifms.citizen.repository;
import com.pcifms.citizen.model.AnonymousTip;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
import java.util.List;
public interface AnonymousTipRepository extends MongoRepository<AnonymousTip, String> {
    Optional<AnonymousTip> findByTipCode(String tipCode);
    List<AnonymousTip> findByStatus(String status);
}
