package com.pcifms.criminal.repository;
import com.pcifms.criminal.model.Criminal;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.*;
public interface CriminalRepository extends MongoRepository<Criminal, String> {
    List<Criminal> findByStatus(String status);
    List<Criminal> findByWantedStatus(String wantedStatus);
    List<Criminal> findByDistrict(String district);
    @Query("{ 'aliases': { $regex: ?0, $options: 'i' } }")
    List<Criminal> findByAliasContaining(String alias);
    @Query("{ 'name': { $regex: ?0, $options: 'i' } }")
    List<Criminal> findByNameContaining(String name);
    @Query("{ 'vehicles.plateNumber': ?0 }")
    List<Criminal> findByVehiclePlate(String plate);
    Optional<Criminal> findByCriminalId(String criminalId);
}
