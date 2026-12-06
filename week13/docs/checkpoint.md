# Week 13 — Checkpoint

## Project Info
- **Name:** John Carlo Valdez
- **Branch:** week13
- **GitHub:** https://github.com/JohnCarlo2345/webdev2.git

## Versions
- **JDK:** 17
- **Spring Boot:** 4.2.0
- **MySQL:** 62.7

## Setup & Run
- **Backend:** `mvn spring-boot:run`
- **Frontend:** `frontend/index.html`
- **Database:** your_project_db

## Principal Resources & Related Tables
- **Principal Resource 1:** Product — table: product
- **Principal Resource 2:** Supplier — table: supplier
- **Related tables:** category, order_detail

## Feature — Test Map
| # | Feature             | How to Verify                                                       |
|---|---------------------|---------------------------------------------------------------------|
| 1 | Load product list   | Open frontend >> "Loading…" >> items appear                         |
| 2 | Empty list state    | No products in DB >> "No items yet." displays                       |
| 3 | Click for details   | Click any list item >> detail card updates with that record's data  |
| 4 | Not-found state     | Manually test /api/products/999 >> error shown, not blank           |
| 5 | Network error state | Stop Spring Boot >> "Request failed" message appears                |
| 6 | Paginated response  | DevTools Network >> Response shows `{ content: [...] }`             |

## Current Defects / Limitations
- Week 13 is READ-ONLY - no POST/PUT/DELETE yet
- No authentication or CSRF - these will be added in Week 15
- Fixed pagination: page=0, size=20 only
- Single origin configured for development only

## INFOMAN1 Database Info
- Shared database: No
- Schema name: your_project_db
