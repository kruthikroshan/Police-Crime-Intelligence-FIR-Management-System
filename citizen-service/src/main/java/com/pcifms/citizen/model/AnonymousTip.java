package com.pcifms.citizen.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Document(collection = "anonymous_tips")
public class AnonymousTip {
    @Id
    private String id;
    private String tipCode;           // anonymous reference code
    private String crimeType;
    private String description;
    private String suspectedLocation;
    private String suspectDescription;
    private String status;            // RECEIVED, UNDER_REVIEW, ACTED_UPON, CLOSED
    private LocalDateTime submittedAt = LocalDateTime.now();
}
