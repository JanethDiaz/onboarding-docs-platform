# API Standards

## REST
- Base path: /api/v1
- Validation errors: 400 with ApiError + violations[]
- Not found: 404 (Phase 2)
- Business conflict: 409 (Phase 2)

## Versioning
- URL versioning (/api/v1) for stability.

## Naming
- plural resources: /employees, /documents
