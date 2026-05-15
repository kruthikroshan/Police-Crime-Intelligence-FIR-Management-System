package com.pcifms.citizen.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "sos_alerts")
public class SosAlert {

    @Id
    private String id;

    private String citizenId;
    private String citizenName;
    private String citizenPhone;

    private double latitude;
    private double longitude;
    private String address;

    private SosStatus status;

    private String respondingOfficerId;
    private String respondingOfficerName;
    private String nearestStationId;

    private List<String> notifiedContacts;  // trusted contact phones

    @CreatedDate
    private LocalDateTime triggeredAt;

    private LocalDateTime respondedAt;
    private LocalDateTime resolvedAt;

    private String resolutionNotes;

    public enum SosStatus {
        TRIGGERED, ACKNOWLEDGED, OFFICER_DISPATCHED, RESOLVED, FALSE_ALARM
    }
}
