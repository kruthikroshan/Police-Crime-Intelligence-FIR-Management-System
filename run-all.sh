#!/bin/bash
# PCIFMS - Start All Services
# Usage: ./run-all.sh

echo "============================================"
echo " PCIFMS - Police Crime Intelligence System"
echo " Starting All 10 Services..."
echo "============================================"

SERVICES=(
  "auth-service:8081"
  "citizen-service:8082"
  "station-service:8083"
  "criminal-service:8084"
  "analytics-service:8085"
  "court-service:8086"
  "jail-service:8087"
  "cyber-service:8088"
  "sos-service:8089"
  "api-gateway:8080"
)

BASE_DIR=$(pwd)
LOG_DIR="$BASE_DIR/logs"
mkdir -p "$LOG_DIR"

for entry in "${SERVICES[@]}"; do
  SVC="${entry%%:*}"
  PORT="${entry##*:}"
  echo ""
  echo ">>> Starting $SVC on port $PORT ..."
  cd "$BASE_DIR/$SVC"
  nohup mvn spring-boot:run > "$LOG_DIR/${SVC}.log" 2>&1 &
  echo "    PID: $! | Log: logs/${SVC}.log"
  cd "$BASE_DIR"
  sleep 3
done

echo ""
echo "============================================"
echo " All services started!"
echo " API Gateway : http://localhost:8080"
echo " Auth Service: http://localhost:8081/swagger-ui.html"
echo " FIR Service : http://localhost:8082/swagger-ui.html"
echo " Station     : http://localhost:8083/swagger-ui.html"
echo " Criminal DB : http://localhost:8084/swagger-ui.html"
echo " Analytics   : http://localhost:8085/swagger-ui.html"
echo " Court       : http://localhost:8086/swagger-ui.html"
echo " Jail        : http://localhost:8087/swagger-ui.html"
echo " Cyber Cell  : http://localhost:8088/swagger-ui.html"
echo " SOS System  : http://localhost:8089/swagger-ui.html"
echo ""
echo " Logs directory: ./logs/"
echo " Stop all: kill \$(cat logs/*.pid)"
echo "============================================"
