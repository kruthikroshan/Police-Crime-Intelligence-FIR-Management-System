package com.pcifms.station.model;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data @NoArgsConstructor
@Document(collection = "case_diaries")
public class CaseDiary {
    @Id private String id;
    private String firId;
    private String firNumber;
    private String officerId;
    private String officerName;
    private List<DiaryEntry> entries = new ArrayList<>();
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime lastUpdated = LocalDateTime.now();

    @Data @NoArgsConstructor
    public static class DiaryEntry {
        private String entryDate;
        private String content;
        private String officerId;
        private LocalDateTime timestamp = LocalDateTime.now();
    }
}
