@echo off
title PCIFMS - Multi-Service Launcher
color 0B

echo ============================================
echo  PCIFMS - Starting All 10 Services...
echo ============================================

cd /d "%~dp0"

echo [1/10] Starting Auth Service (8081)...
start "PCIFMS - Auth Service" cmd /k "cd auth-service && mvn spring-boot:run"
timeout /t 10 /nobreak > nul

echo [2/10] Starting Citizen Service (8082)...
start "PCIFMS - Citizen Service" cmd /k "cd citizen-service && mvn spring-boot:run"

echo [3/10] Starting Station Service (8083)...
start "PCIFMS - Station Service" cmd /k "cd station-service && mvn spring-boot:run"

echo [4/10] Starting Criminal Service (8084)...
start "PCIFMS - Criminal Service" cmd /k "cd criminal-service && mvn spring-boot:run"

echo [5/10] Starting Analytics Service (8085)...
start "PCIFMS - Analytics Service" cmd /k "cd analytics-service && mvn spring-boot:run"

echo [6/10] Starting Court Service (8086)...
start "PCIFMS - Court Service" cmd /k "cd court-service && mvn spring-boot:run"

echo [7/10] Starting Jail Service (8087)...
start "PCIFMS - Jail Service" cmd /k "cd jail-service && mvn spring-boot:run"

echo [8/10] Starting Cyber Service (8088)...
start "PCIFMS - Cyber Service" cmd /k "cd cyber-service && mvn spring-boot:run"

echo [9/10] Starting SOS Service (8089)...
start "PCIFMS - SOS Service" cmd /k "cd sos-service && mvn spring-boot:run"

timeout /t 5 /nobreak > nul
echo [10/10] Starting API Gateway (8080)...
start "PCIFMS - API Gateway" cmd /k "cd api-gateway && mvn spring-boot:run"

echo ============================================
echo  All windows opened. 
echo  Gateway will be at: http://localhost:8080
echo ============================================
pause
