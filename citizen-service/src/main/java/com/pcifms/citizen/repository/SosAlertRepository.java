package com.pcifms.citizen.repository;

import com.pcifms.citizen.model.SosAlert;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SosAlertRepository extends MongoRepository<SosAlert, String> {
    List<SosAlert> findByCitizenId(String citizenId);
    List<SosAlert> findByStatus(SosAlert.SosStatus status);
    List<SosAlert> findByNearestStationId(String stationId);
    List<SosAlert> findByRespondingOfficerId(String officerId);
}
