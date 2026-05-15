package com.pcifms.station.model;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data @NoArgsConstructor
@Document(collection = "officers")
public class Officer {
    @Id private String id;
    private String userId;
    private String badgeNumber;
    private String name;
    private String rank;    // CONSTABLE, HEAD_CONSTABLE, ASI, SI, INSPECTOR, DSP, SP
    private String stationId;
    private String stationName;
    private String phone;
    private String email;
    private String currentShift;   // MORNING, EVENING, NIGHT
    private int activeCaseCount = 0;
    private List<String> assignedCaseIds = new ArrayList<>();
    private boolean onDuty = false;
    private double latitude;
    private double longitude;
    private LocalDateTime lastLocationUpdate;
    private LocalDateTime joinedAt = LocalDateTime.now();
    private boolean active = true;
}
