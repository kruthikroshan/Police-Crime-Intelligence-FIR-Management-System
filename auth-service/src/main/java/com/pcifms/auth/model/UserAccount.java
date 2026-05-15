package com.pcifms.auth.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "user_accounts")
public class UserAccount {
    @Id
    private String id;

    @Indexed(unique = true)
    private String username;

    private String password;

    @Indexed(unique = true)
    private String email;

    private String fullName;
    private String phone;
    private String badgeNumber;   // for officers
    private String stationId;     // for station-level users
    private String districtId;

    private List<String> roles;   // CITIZEN, OFFICER, SI, SP, CYBER_OFFICER, COURT_OFFICIAL, JAIL_AUTHORITY, ADMIN

    private boolean active;
    private boolean locked;

    private LocalDateTime createdAt;
    private LocalDateTime lastLogin;
    private String createdBy;
}
