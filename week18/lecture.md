# Week18 Final Lecture

## Full‑Stack Architecture & Data Flow
A typical request flows like this:
1. **Vanilla JS (frontend)** fetches the CSRF token, then sends a credentialed JSON fetch request.
2. **Spring Boot Controller** receives the HTTP request.
3. **Service Layer** contains the business rules, validation, and `@Transactional` boundaries.
4. **Repository / JPA** performs the database mapping.
5. **MySQL** persists or rolls back the transaction atomically.
6. The response travels back through the same layers to the browser.

DTO boundaries separate the API contract from internal entity models. Centralized error handling returns meaningful semantic HTTP status codes instead of raw stack traces.

## Security Rationale
- **Passwords**: Stored using BCrypt adaptive hashing. Plaintext passwords are never saved.
- **Authentication**: Server‑side session cookies managed by Spring Security.
- **Authorization**: Backend‑enforced roles (`READER` and `MANAGER`). Direct API requests are rejected even if the frontend hides buttons.
- **CSRF**: Required for all state‑changing POST/PUT/DELETE requests.
- **Database Identity**: The application runtime MySQL user is restricted and does NOT have root, ALTER, or DROP privileges.

## Business Rules & Transaction Boundary
The multi‑record workflow is atomic. The entire transaction either commits fully or rolls back completely. If an exception is thrown after the first database write, **no partial changes remain** in MySQL. This prevents inconsistent data. Concurrency control at this stage relies on default database transaction isolation.

## Testing, Debugging & Release
- **Service unit tests**: Isolate business rules using Mockito.
- **API/security tests**: Verify HTTP status codes, role enforcement, and Spring Security filters.
- **MySQL integration tests**: Prove real commit and rollback behavior against an actual MySQL database.
- **Fixed Defect**: Empty item names could previously be saved because validation only existed in the frontend. The root cause was missing backend validation in the service layer. The fix was adding `name.trim().isEmpty()` validation inside `ItemService.save()`.
- **Release**: The packaged `.jar` is built using the Maven wrapper and started with environment variables for secrets.

## Individual Design Tradeoff
**Tradeoff**: I chose same‑origin deployment where Spring Boot serves both the REST API and the vanilla JS static frontend.
- **Advantage**: Much simpler session cookie and CSRF configuration. No complex CORS setup.
- **Disadvantage**: Frontend and backend cannot be independently deployed to different servers.
