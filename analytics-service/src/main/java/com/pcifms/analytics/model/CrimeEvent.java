package com.pcifms.analytics.model;
import lombok.Data; import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data @NoArgsConstructor @Document(collection = "crime_events")
public class CrimeEvent {
    @Id private String id;
    private String firId;
    private String firNumber;
    private String crimeType;
    private String district;
    private String area;
    private double latitude;
    private double longitude;
    private LocalDateTime crimeDateTime;
    private boolean resolved = false;
    private LocalDateTime resolvedAt;
    private int hotspotScore = 0;
    private LocalDateTime recordedAt = LocalDateTime.now();
}
