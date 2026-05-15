# PCIFMS Complete Setup Guide

## Step 1 — Install Prerequisites

### Java 17
```bash
# Ubuntu/Debian
sudo apt update && sudo apt install openjdk-17-jdk -y
java -version  # should show Java 17

# macOS
brew install openjdk@17

# Windows
# Download from: https://adoptium.net/
```

### Maven 3.8+
```bash
# Ubuntu/Debian
sudo apt install maven -y
mvn -version

# macOS
brew install maven

# Windows
# Download from: https://maven.apache.org/download.cgi
```

### MongoDB 7
```bash
# Ubuntu
wget -qO - https://www.mongodb.org/static/pgp/server-7.0.asc | sudo apt-key add -
echo "deb [ arch=amd64 ] https://repo.mongodb.org/apt/ubuntu focal/mongodb-org/7.0 multiverse" | sudo tee /etc/apt/sources.list.d/mongodb-org-7.0.list
sudo apt update && sudo apt install -y mongodb-org
sudo systemctl start mongod
sudo systemctl enable mongod

# macOS
brew tap mongodb/brew
brew install mongodb-community@7.0
brew services start mongodb-community@7.0

# Windows
# Download from: https://www.mongodb.com/try/download/community
```

---

## Step 2 — Start MongoDB

```bash
# Linux/macOS
mongod --dbpath /data/db

# Or as service (Linux)
sudo systemctl start mongod

# Verify
mongosh --eval "db.runCommand({ping:1})"
```

---

## Step 3 — Build and Run Services

### Option A — Run individually (Recommended for development)

Open 10 terminals, one per service:

```bash
# Terminal 1 — Auth Service (MUST START FIRST)
cd pcifms/auth-service
mvn spring-boot:run
# Wait for: "Started AuthServiceApplication on port 8081"

# Terminal 2 — Citizen Service
cd pcifms/citizen-service
mvn spring-boot:run

# Terminal 3 — Station Service
cd pcifms/station-service
mvn spring-boot:run

# Terminal 4 — Criminal Service
cd pcifms/criminal-service
mvn spring-boot:run

# Terminal 5 — Analytics Service
cd pcifms/analytics-service
mvn spring-boot:run

# Terminal 6 — Court Service
cd pcifms/court-service
mvn spring-boot:run

# Terminal 7 — Jail Service
cd pcifms/jail-service
mvn spring-boot:run

# Terminal 8 — Cyber Service
cd pcifms/cyber-service
mvn spring-boot:run

# Terminal 9 — SOS Service
cd pcifms/sos-service
mvn spring-boot:run

# Terminal 10 — API Gateway (Start LAST)
cd pcifms/api-gateway
mvn spring-boot:run
```

### Option B — Run all at once (Linux/macOS)
```bash
cd pcifms
chmod +x run-all.sh
./run-all.sh
```

### Option C — Docker Compose (Requires Docker)
```bash
cd pcifms
docker-compose up --build
```

---

## Step 4 — Verify Services Are Running

Open browser and check health endpoints:

| Service       | Health URL                                    |
|---------------|-----------------------------------------------|
| Auth          | http://localhost:8081/api/auth/health         |
| Citizen/FIR   | http://localhost:8082/api/firs/health         |
| Station       | http://localhost:8083/api/stations/health     |
| Criminal DB   | http://localhost:8084/api/criminals/health    |
| Analytics     | http://localhost:8085/api/analytics/health    |
| Court         | http://localhost:8086/api/courts/health       |
| Jail          | http://localhost:8087/api/inmates/health      |
| Cyber Cell    | http://localhost:8088/api/cyber/health        |
| SOS           | http://localhost:8089/api/sos/health          |

All should return: `{"status":"UP","service":"service-name"}`

---

## Step 5 — Access Swagger UI

Each service has full Swagger documentation:

- Auth:     http://localhost:8081/swagger-ui.html
- FIR:      http://localhost:8082/swagger-ui.html
- Station:  http://localhost:8083/swagger-ui.html
- Criminal: http://localhost:8084/swagger-ui.html
- Court:    http://localhost:8086/swagger-ui.html
- Jail:     http://localhost:8087/swagger-ui.html
- Cyber:    http://localhost:8088/swagger-ui.html
- SOS:      http://localhost:8089/swagger-ui.html

---

## Step 6 — Default Login Credentials

The auth-service auto-seeds these users on first startup:

| Role     | Email                    | Password    | Port |
|----------|--------------------------|-------------|------|
| Admin    | admin@pcifms.gov.in      | Admin@123   | 8081 |
| Citizen  | citizen@test.com         | Test@123    | 8082 |
| Officer  | officer@pcifms.gov.in    | Officer@123 | 8083 |
| SI       | si@pcifms.gov.in         | SI@123456   | 8083 |
| SP       | sp@pcifms.gov.in         | SP@123456   | 8083 |
| Court    | court@pcifms.gov.in      | Court@123   | 8086 |
| Jail     | jail@pcifms.gov.in       | Jail@1234   | 8087 |
| Cyber    | cyber@pcifms.gov.in      | Cyber@123   | 8088 |

---

## Step 7 — Test with Postman

1. Open Postman
2. Click Import → Upload `PCIFMS-API-Tests.postman_collection.json`
3. Start with "Login - Admin" → copy token from response
4. Set `{{TOKEN}}` variable = copied token
5. Test all APIs in order

---

## Common Issues & Fixes

### "Port already in use"
```bash
# Find what is using port 8081
lsof -i :8081
# Kill it
kill -9 <PID>
```

### "MongoDB connection refused"
```bash
# Check if MongoDB is running
sudo systemctl status mongod
# Start it
sudo systemctl start mongod
```

### "Cannot find main class" / Build error
```bash
cd <service-folder>
mvn clean install -DskipTests
mvn spring-boot:run
```

### First build is slow
Maven downloads dependencies on first build (500MB+). Subsequent builds are fast.

---

## MongoDB Data Viewer

Install MongoDB Compass (GUI) to view data:
Download: https://www.mongodb.com/products/compass

Connect to: `mongodb://localhost:27017`

Databases created automatically:
- pcifms_auth
- pcifms_citizen
- pcifms_station
- pcifms_criminal
- pcifms_analytics
- pcifms_court
- pcifms_jail
- pcifms_cyber
- pcifms_sos
