# Week 16 Lecture

## Test Layer Choices & Limitations
- **Service unit tests**: Use Mockito, fast, isolate business rules, but cannot prove real MySQL constraints or rollback.
- **API / security tests**: Use MockMvc, verify HTTP status, JSON, Spring Security filters, but still not a real browser.
- **MySQL integration tests**: Hit a real MySQL database; this is the only way to prove commit and rollback behavior. H2 is fast but cannot prove MySQL‑specific behavior.

## Rollback False‑Positive Risk
If the test method itself is annotated `@Transactional`, the whole test wraps everything, and you cannot see a real production rollback. To avoid this, the service method has `@Transactional`, but the test class/method does NOT. We read the database from a completely separate transaction after calling the service.

## Diagnosed Defect
**Defect**: Empty item name could still be saved to database.
**Root cause**: No validation in service layer; only frontend checked it.
**Fix**: Added `if(name.trim().isEmpty())` validation inside ItemService.save().
**Retest**: Unit test saveRejectsEmptyName now fails when trying to save empty name.

## Configuration & Logging
Development, test, and release databases are separated. Secrets are stored in environment variables and never committed to Git. Passwords and cookies are never logged.
