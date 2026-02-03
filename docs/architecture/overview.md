# Architecture Overview

**DEMO 1: Onboarding & Docs Platform**

## Goals
- Employee onboarding (REST)
- Document generation (PDF via JasperReports)
- Legacy integration (SOAP)
- OracleDB with Liquibase migrations
- Enterprise deploy (WAR for Tomcat + WebSphere guide)

## Layered Architecture (target)
- controller: REST endpoints
- service: business orchestration and transactions
- repository: data access
- entity: JPA models
- dto + mapper: API contracts and mapping
- exception: global error handling

## Non-Goals (MVP)
- AuthN/AuthZ (can be Phase 7+)
- Async processing/queues (can be Phase 7+)
- External storage for PDFs (DB BLOB for MVP)
