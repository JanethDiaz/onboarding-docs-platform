# Architecture Decisions (ADR-lite)

## 1) Packaging as WAR
We package the application as WAR to match enterprise environments (Tomcat/WAS).

## 2) DB in Docker only
Only OracleDB runs in Docker for local development. Apps are not dockerized.

## 3) Layered design
Separation of concerns for maintainability and testability.

## 4) Error handling standard
Single JSON error model via @RestControllerAdvice for client consistency.

## 5) Profiles
- local: dev defaults
- prod: environment/JNDI driven, no secrets in repo
