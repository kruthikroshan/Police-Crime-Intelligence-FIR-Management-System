package com.pcifms.sos.repository;
import com.pcifms.sos.model.SosAlert;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
public interface SosAlertRepository extends MongoRepository<SosAlert, String> {
    List<SosAlert> findByStatus(String status);
    List<SosAlert> findByCitizenId(String citizenId);
    List<SosAlert> findByNearestStationId(String stationId);
}
