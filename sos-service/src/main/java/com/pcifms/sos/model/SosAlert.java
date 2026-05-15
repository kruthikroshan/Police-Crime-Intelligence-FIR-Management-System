package com.pcifms.sos.model;
import lombok.Data; import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.*;

@Data @NoArgsConstructor @Document(collection = "sos_alerts")
public class SosAlert {
    @Id private String id;
    private String alertCode;           // SOS-20250101-000001
    private String citizenId;
    private String citizenName;
    private String citizenPhone;
    private double latitude;
    private double longitude;
    private String locationDescription;
    private String alertType;           // EMERGENCY, WOMEN_SAFETY, MEDICAL, CRIME_IN_PROGRESS
    private String status;              // ACTIVE, RESPONDED, RESOLVED, FALSE_ALARM
    private String respondingOfficerId;
    private String respondingOfficerName;
    private String nearestStationId;
    private long responseTimeSeconds;
    private String resolution;
    private List<String> notifiedContacts = new ArrayList<>();
    private LocalDateTime triggeredAt = LocalDateTime.now();
    private LocalDateTime respondedAt;
    private LocalDateTime resolvedAt;
}
