# Week17 Lecture

## Deployment Topology
The application uses the **same‑origin deployment model**: the Spring Boot server serves both the REST API and the vanilla JS static frontend. This avoids complex cross‑origin CORS and cookie/CSRF configuration for session authentication.

## Configuration & Cookie Decisions
- **Secrets**: Database credentials are stored as environment variables only. No real passwords are committed to Git.
- **Cookies**: Session cookies are handled by Spring Security. In a real public release, HTTPS, Secure, and SameSite flags would be enabled.
- **CORS**: Since frontend and API are served from the same origin, no broad CORS rules are required.

## Schema Release Strategy
- A database administrator manually creates the database and restricted application user.
- The runtime application MySQL user has only SELECT, INSERT, UPDATE, DELETE — **NO ALTER or DROP**.
- Hibernate is set to `validate` in release mode so the application cannot automatically alter the schema.

## One UAT Finding
During the clean packaged rehearsal, I found that if the MySQL database was not completely empty before startup, some old sample data from development was still present.
**Fix**: Always use a brand‑new disposable database for every release rehearsal.

## Recovery Limitations
There is no automated backup/restore script included in this release. Manual database backup is the only recovery method at this stage.
