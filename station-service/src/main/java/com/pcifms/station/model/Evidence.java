package com.pcifms.station.model;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data @NoArgsConstructor
@Document(collection = "evidence")
public class Evidence {
    @Id private String id;
    private String firId;
    private String firNumber;
    private String evidenceType;   // PHYSICAL, DIGITAL, DOCUMENT, WITNESS_STATEMENT, PHOTO, VIDEO
    private String description;
    private String fileUrl;
    private String collectedBy;
    private LocalDateTime collectedAt = LocalDateTime.now();
    private String currentLocation;
    private List<String> custodyChain = new ArrayList<>();
    private String condition;      // GOOD, DAMAGED, CRITICAL
    private String courtStatus;    // WITH_POLICE, SUBMITTED_TO_COURT, RETURNED
}
