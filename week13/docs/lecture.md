# Week 13 — Lecture Notes

## 1. Architecture & Responsibilities
- **Browser (Frontend):** Renders HTML/CSS, handles user interaction, fetches JSON via JavaScript fetch API. Does NOT connect directly to MySQL.
- **Spring Boot (Backend):** Runs on port 8080. Receives HTTP requests >> Controller >> Service >> Repository >> MySQL. Returns JSON responses.
- **MySQL (Database):** Stores records and enforces constraints. Only accessed by the backend, never directly by the browser.

## 2. Endpoint Contract Table

| Method | Path                  | Request Params | Success Response               | Error Response       |
|--------|-----------------------|----------------|--------------------------------|----------------------|
| GET    | /api/products         | page=0&size=20 | { content: [...], totalPages } | 500 Server Error     |
| GET    | /api/products/{id}    | id (path)      | Single Product JSON object     | 404 Not Found        |

- Pagination: Records are inside `page.content`, NOT a raw array. Empty list = `content: []` with status 200 OK, NOT 404.
- Errors: 404 = path/ID not found, 500 = backend/database failure.

## 3. Origins & CORS Explanation
- **Origin definition:** scheme + host + port. Example:
  - Frontend origin: `http://localhost:5500` (VS Code Live Server)
  - Backend origin: `http://localhost:8080` (Spring Boot)
  - These are DIFFERENT origins even on the same computer.
- **CORS:** Browser security policy that prevents a page from making requests to a different origin unless that origin explicitly allows it.
- **Solution:** Created `WebConfig.java` — explicitly allows my frontend origin. Did NOT use `mode: "no-cors"` because that would make the JSON response unreadable.
- **No secrets in browser config:** `API_BASE` is public — never put passwords/keys in frontend code.

## 4. DTO / Boundary Explanation
- **Controller → Service → Repository** layers are maintained.
- Entities (`@Entity`) map directly to MySQL tables — they stay in the backend.
- JSON returned to the frontend only exposes necessary fields — JPA internal details like lazy loading are not serialized into responses.

## 5. One DevTools Diagnosis
- **Symptom:** First request failed — Network tab showed status 404. Console: "Failed to load resource: the server responded with a status of 404".
- **Root Cause:** Controller `@RequestMapping` was missing the `/api` prefix — I wrote `/products` instead of `/api/products`.
- **Fix:** Updated to `@RequestMapping("/api/products")`. Verified in DevTools Network — now returns 200 OK with JSON body in the Response tab.
