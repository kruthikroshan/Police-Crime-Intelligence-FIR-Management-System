package com.pcifms.court.model;
import lombok.Data; import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.*;

@Data @NoArgsConstructor @Document(collection = "court_cases")
public class CourtCase {
    @Id private String id;
    private String caseNumber;          // CC-2025-00001
    private String firId;
    private String firNumber;
    private String chargesheet;
    private String accusedNames;
    private String sections;            // IPC sections
    private String status;              // FILED, HEARING, JUDGEMENT_PENDING, CONVICTED, ACQUITTED, DISCHARGED
    private List<String> hearingDates = new ArrayList<>();
    private String nextHearingDate;
    private String judgeName;
    private String courtName;
    private String judgment;
    private String sentence;
    private List<String> witnesses = new ArrayList<>();
    private List<String> evidenceList = new ArrayList<>();
    private List<String> updateHistory = new ArrayList<>();
    private LocalDateTime filedAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
}
