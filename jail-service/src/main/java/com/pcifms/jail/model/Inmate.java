package com.pcifms.jail.model;
import lombok.Data; import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate; import java.time.LocalDateTime;
import java.util.*;

@Data @NoArgsConstructor @Document(collection = "inmates")
public class Inmate {
    @Id private String id;
    private String inmateNumber;       // JL-2025-00001
    private String criminalId;
    private String name;
    private String aadhaarNumber;
    private String caseNumber;
    private String firNumber;
    private String cellNumber;
    private String jailName;
    private String status;             // UNDER_TRIAL, CONVICTED, RELEASED, TRANSFERRED
    private LocalDate entryDate;
    private LocalDate expectedReleaseDate;
    private LocalDate actualReleaseDate;
    private int conductScore = 100;    // 100 = perfect, decreases for violations
    private List<String> violations = new ArrayList<>();
    private List<String> goodConductNotes = new ArrayList<>();
    private List<VisitLog> visitHistory = new ArrayList<>();
    private boolean paroleEligible = false;
    private String paroleEligibilityReason;
    private String healthStatus;
    private LocalDateTime createdAt = LocalDateTime.now();

    @Data @NoArgsConstructor
    public static class VisitLog {
        private String visitorName;
        private String visitorId;
        private String relationship;
        private LocalDateTime visitTime;
        private String purpose;
        private String approvedBy;
    }
}
