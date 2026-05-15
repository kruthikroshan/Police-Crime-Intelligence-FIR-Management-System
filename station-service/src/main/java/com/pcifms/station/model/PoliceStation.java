package com.pcifms.station.model;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

@Data @NoArgsConstructor
@Document(collection = "police_stations")
public class PoliceStation {
    @Id private String id;
    private String stationCode;
    private String stationName;
    private String address;
    private String district;
    private String state;
    private String phone;
    private String inChargeId;
    private String inChargeName;
    private List<String> officerIds = new ArrayList<>();
    private boolean active = true;
}
