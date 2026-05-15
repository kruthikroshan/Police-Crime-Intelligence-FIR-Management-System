# PCIFMS — Police Crime Intelligence & FIR Management System
Java 17 | Spring Boot 3 | MongoDB

## About
PCIFMS is a government-grade digital platform to modernize FIR filing, criminal intelligence, court integration, jail management and cybercrime response across police stations. It replaces paper workflows with a secure, auditable, multilingual, and mobile-first system that supports citizens, field officers, station managers, district leadership, courts, and jail authorities.

## Key Benefits for Government & Citizens
- Reduces paperwork and manual overhead across stations.
- Enables real-time case tracking and transparent citizen notifications.
- Provides district-level crime intelligence, hotspots and predictive patrol recommendations.
- Secures evidence handling with a digital chain of custody for court admissibility.
- Routes cyber complaints automatically to specialized cyber cells.
- Supports anonymous tips and a one-tap SOS for women and vulnerable citizens.

## User Roles & Core Features
1. Citizen
	- Aadhaar/mobile registration, online FIR filing, evidence upload, anonymous tips, SOS button, multilingual UI, FIR status tracking.
2. Police Officer (Constable / SI Field)
	- Assigned case dashboard, digital case diary, suspect/witness management, evidence logging, offline mobile app, SOS response.
3. Station Inspector (SI / OIC)
	- FIR approval/rejection, officer assignment, station dashboard, evidence locker approval, chargesheet review.
4. Superintendent of Police (SP / DCP)
	- District crime intelligence, heatmaps, cross-station case view, resource allocation advisor, performance analytics.
5. Cyber Crime Cell Officer
	- Auto-routed cyber queue, digital evidence vault, IP/device tracing, bank flags, I4C sync, takedown generation.
6. Court Official
	- Receive digital chargesheets, manage hearings, request evidence, issue judgments and bail orders.
7. Jail Authority
	- Inmate registration, cell allocation, visitor logs, conduct records, parole eligibility, court production scheduling.
8. System Administrator
	- User & role management, system health dashboards, audit log viewer, backup management, API integrations, DR failover.

## How Government Uses PCIFMS
- Centralized, auditable criminal records and chargesheets for faster judicial coordination.
- District command centers use real-time heatmaps and AI recommendations for better patrolling and resource planning.
- Cyber cell integration with national databases (I4C) and bank APIs for rapid fraud mitigation.
- Automated reporting to comply with national programmes (CCTNS, e-Courts, Smart Cities). 

## How Citizens Use PCIFMS
- File FIRs online (or at kiosks) with multimedia evidence and track status via SMS/push notifications.
- Submit anonymous tips and trigger SOS with GPS for immediate assistance.
- Access multilingual support and digital summons/updates from courts.

## Technology & Deployment (high level)
- Backend: Java 17, Spring Boot 3 (microservices)
- Database: MongoDB (per-service databases + GridFS for large evidence)
- Messaging: Apache Kafka for events
- Cache: Redis for sessions and OTPs
- Containerization: Docker + Kubernetes
- CI/CD: GitHub Actions + ArgoCD

## Quick Start (local)
Prerequisites: Java 17, Maven, MongoDB running locally

Run a service (example):
```bash
cd auth-service && mvn spring-boot:run
```

## Files
- Service code and configs live under the `pcifms/` subfolders (e.g., `citizen-service`, `station-service`, `api-gateway`).

## Contributing
Please follow internal contribution guidelines and do not commit sensitive keys or PII. For code changes, open a PR against `main` and include test coverage where applicable.

---
Updated README with project overview, roles, features, and usage guidance.

