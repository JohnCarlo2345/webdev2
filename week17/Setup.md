# Week17 Setup & Deployment Guide

## Prerequisites
- Java 17
- Maven (or use the included Maven wrapper `mvnw`)
- MySQL Server (a clean, disposable database, NOT your development database)

## Environment Variables (SECRETS ARE NEVER COMMITTED)
```

SPRING_DATASOURCE_URL=jdbc:mysql://[localhost:3306/release_db](https://localhost:3306/release_db)
SPRING_DATASOURCE_USERNAME=restricted_app_user
SPRING_DATASOURCE_PASSWORD=PLACEHOLDER_SECRET_PASSWORD

```

## Build Command
```

mvnw clean verify

```

## Run the Packaged Release
```

java -jar target/webdev2-week17-0.0.1-SNAPSHOT.jar

```

## Schema & User Provisioning
1. The database schema owner (DBA) manually creates the database and restricted MySQL application user.
2. The application runtime user **does NOT receive ALTER or DROP privileges**.
3. Hibernate `ddl-auto` is set to `validate` in the release profile.
4. Test users (`reader` and `manager`) are provisioned automatically by DemoDataLoader on first startup if missing.

## Verification
- Open `http://localhost:8080`
- Attempt to access without login (should be protected)
- Login as manager and create an item
- Restart the server and confirm data persists
