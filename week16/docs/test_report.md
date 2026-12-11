# Test Report

## Command
`mvnw.cmd test`

## Environment
- Spring Boot 3.2.0
- Java 17
- Separate MySQL test database

## Executed Counts
- Service unit tests: 3 / 3 passed
- API / security tests: 5 / 5 passed
- MySQL integration tests: 2 / 2 passed
- Browser UAT: 8 manual cases executed

## Transaction Pre / Post State
Commit test: both records exist after service call.
Rollback test: zero records exist after forced failure.

## Regression Summary
After fixing empty‑name validation, all old week15 authentication, CRUD, and security tests still pass. No regression introduced.
