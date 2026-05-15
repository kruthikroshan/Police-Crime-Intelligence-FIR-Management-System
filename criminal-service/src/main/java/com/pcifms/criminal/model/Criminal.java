package com.pcifms.criminal.model;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.*;

@Data @NoArgsConstructor
@Document(collection = "criminals")
public class Criminal {
    @Id private String id;
    private String criminalId;       // PCF-CRIM-00001
    private String name;
    private List<String> aliases = new ArrayList<>();
    private String dateOfBirth;
    private String gender;
    private String nationality = "Indian";
    private String aadhaarNumber;
    private String address;
    private String district;
    private String state;
    private String phone;
    private String photoUrl;
    private String status;           // ACTIVE, ARRESTED, ON_BAIL, ABSCONDING, DECEASED
    private List<String> crimeHistory = new ArrayList<>();     // list of FIR numbers
    private List<String> knownAssociates = new ArrayList<>();  // other criminal IDs
    private List<VehicleRecord> vehicles = new ArrayList<>();
    private String dangerLevel;      // LOW, MEDIUM, HIGH, EXTREME
    private List<String> gangAffiliations = new ArrayList<>();
    private String wantedStatus;     // NOT_WANTED, LOCAL, STATE, NATIONAL, INTERPOL
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    @Data @NoArgsConstructor
    public static class VehicleRecord {
        private String plateNumber;
        private String vehicleType;
        private String color;
        private String make;
        private boolean stolen = false;
    }
}
