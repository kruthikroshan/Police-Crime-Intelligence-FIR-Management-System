package com.pcifms.citizen.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Document(collection = "citizens")
public class Citizen {
    @Id
    private String id;
    private String userId;         // link to auth service user
    private String name;
    private String email;
    private String phone;
    private String aadhaarNumber;  // masked in responses
    private String address;
    private String district;
    private String state;
    private List<String> sosContacts = new ArrayList<>();
    private LocalDateTime registeredAt = LocalDateTime.now();
}
