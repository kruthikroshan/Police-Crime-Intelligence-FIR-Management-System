package com.pcifms.station.repository;
import com.pcifms.station.model.PoliceStation;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List; import java.util.Optional;
public interface PoliceStationRepository extends MongoRepository<PoliceStation, String> {
    Optional<PoliceStation> findByStationCode(String code);
    List<PoliceStation> findByDistrict(String district);
}
