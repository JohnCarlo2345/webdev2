# Week18 Final Test Report

## Environment
- Clean Git checkout of the `finals` branch
- Java 17
- Maven wrapper (`mvnw`)
- New disposable MySQL database
- Packaged `.jar` release, NOT IDE run

## Executed Automated Tests
1. **Service Unit Tests (3 / 3 Passed)**
   - `saveRejectsEmptyName`
   - `saveAcceptsValidName`
   - `findByIdReturnsEmptyWhenNotFound`

2. **API / Security Tests (5 / 5 Passed)**
   - `anonymousGetItemsIsDenied`
   - `readerCanReadItems`
   - `readerCannotCreateItem`
   - `managerCanCreateItem`
   - `getItemNotFoundReturns404`

3. **MySQL Integration Tests (2 / 2 Passed)**
   - `multiRecordCommitsSuccessfully`
   - `failedTransactionRollsBackBothRecords`

## Browser Acceptance Results
All required authenticated workflows, negative cases, security cases, and transaction cases were manually verified in the running browser application.

## Restart Persistence
After creating items, stopping the packaged server, and restarting the `.jar`, all previously saved data remained present in MySQL.

## Remaining Known Limitations
1. No automated database backup or restore script.
2. No real public HTTPS deployment.
3. No advanced pagination or filtering.
4. No user‑owned record ownership enforcement beyond simple global roles.
