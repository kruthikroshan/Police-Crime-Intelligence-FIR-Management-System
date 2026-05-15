package com.pcifms.auth.repository;

import com.pcifms.auth.model.UserAccount;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
import java.util.List;

public interface UserAccountRepository extends MongoRepository<UserAccount, String> {
    Optional<UserAccount> findByUsername(String username);
    Optional<UserAccount> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    List<UserAccount> findByRolesContaining(String role);
    List<UserAccount> findByStationId(String stationId);
}
