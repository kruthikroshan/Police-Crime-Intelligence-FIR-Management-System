package com.pcifms.cyber.model;
import lombok.Data; import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.*;

@Data @NoArgsConstructor @Document(collection = "cyber_complaints")
public class CyberComplaint {
    @Id private String id;
    private String complaintNumber;      // CYBER-2025-00001
    private String citizenId;
    private String citizenName;
    private String citizenPhone;
    private String crimeType;            // UPI_FRAUD, HACKING, CYBERBULLYING, RANSOMWARE, DATA_THEFT, FAKE_WEBSITE, SEXTORTION
    private String description;
    private String suspectDetails;
    private String suspectIpAddress;
    private String suspectPhone;
    private String deviceUsed;
    private List<String> evidenceUrls = new ArrayList<>();
    private List<String> transactionIds = new ArrayList<>();
    private List<String> suspectUrls = new ArrayList<>();
    private double amountLost = 0;
    private String bankName;
    private String accountNumber;
    private String upiId;
    private String status;               // FILED, UNDER_INVESTIGATION, ESCALATED, RESOLVED, CLOSED
    private String assignedOfficerId;
    private String priority;             // HIGH, MEDIUM, LOW
    private List<String> updateHistory = new ArrayList<>();
    private LocalDateTime incidentDateTime;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
}
