# Test Matrix

## 3 SERVICE TESTS
1. saveRejectsEmptyName → empty name throws exception → expected: save never called
2. saveAcceptsValidName → valid name saves successfully → expected: repository.save executed
3. findByIdReturnsEmptyWhenNotFound → id 999 → expected: Optional.empty

## 5 API / SECURITY TESTS
1. anonymousGetItemsIsDenied → anonymous GET /api/items → expected: 4xx
2. readerCanReadItems → READER GET /api/items → expected: 200
3. readerCannotCreateItem → READER POST /api/items → expected: 403
4. managerCanCreateItem → MANAGER POST /api/items → expected: 200
5. getItemNotFoundReturns404 → GET /api/items/99999 → expected: 404

## 2 MYSQL INTEGRATION TESTS
1. multiRecordCommitsSuccessfully → create two items, no failure → both rows present
2. failedTransactionRollsBackBothRecords → create two items then throw → neither row present

## 8 BROWSER ACCEPTANCE CASES
1. Login as manager succeeds
2. Login as reader succeeds
3. Wrong password login fails
4. Manager can create new item
5. Reader cannot click create button / cannot POST
6. Update existing item as manager
7. Delete item as manager
8. Logout, then protected list is denied
