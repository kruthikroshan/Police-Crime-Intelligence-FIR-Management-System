package com.pcifms.citizen.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Document(collection = "firs")
public class FIR {
    @Id
    private String id;
    private String firNumber;           // auto-generated e.g. FIR-2025-00001
    private String citizenId;
    private String citizenName;
    private String citizenPhone;
    private String crimeType;           // THEFT, ASSAULT, CYBERCRIME, MISSING, DOMESTIC_VIOLENCE, MURDER, FRAUD, OTHER
    private String description;
    private String incidentLocation;
    private String incidentDistrict;
    private LocalDateTime incidentDateTime;
    private String suspectDescription;
    private List<String> evidenceUrls = new ArrayList<>();
    private String status;              // FILED, UNDER_INVESTIGATION, CHARGESHEET_SUBMITTED, CLOSED, REJECTED
    private String assignedOfficerId;
    private String assignedOfficerName;
    private String stationId;
    private boolean anonymous = false;
    private String priority;            // HIGH, MEDIUM, LOW
    private String rejectionReason;
    private List<String> updateHistory = new ArrayList<>();
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
}
