package com.pcifms.station.repository;
import com.pcifms.station.model.Officer;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List; import java.util.Optional;
public interface OfficerRepository extends MongoRepository<Officer, String> {
    Optional<Officer> findByBadgeNumber(String badge);
    List<Officer> findByStationId(String stationId);
    List<Officer> findByRank(String rank);
    List<Officer> findByStationIdAndOnDuty(String stationId, boolean onDuty);
}
