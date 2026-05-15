package com.pcifms.auth.service;

import com.pcifms.auth.model.User;
import com.pcifms.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class DataSeederService implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedUser("Admin User", "admin@pcifms.gov.in", "Admin@123", "ADMIN", null, null);
        seedUser("Test Citizen", "citizen@test.com", "Test@123", "CITIZEN", null, null);
        seedUser("Officer Kumar", "officer@pcifms.gov.in", "Officer@123", "OFFICER", "PCF001", "STN001");
        seedUser("SI Sharma", "si@pcifms.gov.in", "SI@123456", "SI", "PCF002", "STN001");
        seedUser("SP Reddy", "sp@pcifms.gov.in", "SP@123456", "SP", "PCF003", "DIST001");
        seedUser("Court Clerk", "court@pcifms.gov.in", "Court@123", "COURT", null, null);
        seedUser("Jail Warden", "jail@pcifms.gov.in", "Jail@1234", "JAIL", null, null);
        seedUser("Cyber Officer", "cyber@pcifms.gov.in", "Cyber@123", "CYBER", "PCF004", "CYBER001");
        log.info("=== PCIFMS Default Users Seeded ===");
        log.info("admin@pcifms.gov.in / Admin@123");
        log.info("citizen@test.com / Test@123");
        log.info("officer@pcifms.gov.in / Officer@123");
        log.info("si@pcifms.gov.in / SI@123456");
        log.info("sp@pcifms.gov.in / SP@123456");
        log.info("court@pcifms.gov.in / Court@123");
        log.info("jail@pcifms.gov.in / Jail@1234");
        log.info("cyber@pcifms.gov.in / Cyber@123");
    }

    private void seedUser(String name, String email, String password, String role, String badge, String stationId) {
        if (!userRepository.existsByEmail(email)) {
            User u = new User();
            u.setName(name);
            u.setEmail(email);
            u.setPassword(passwordEncoder.encode(password));
            u.setRole(role);
            u.setBadgeNumber(badge);
            u.setStationId(stationId);
            u.setPhone("9999999999");
            userRepository.save(u);
        }
    }
}
