# Week17 Release UAT

## Test Environment
- Clean Git checkout of week17 branch
- New disposable MySQL database
- Packaged `.jar` build, NOT running directly from IDE

## 6 Release UAT Scenarios

### 1. Anonymous Protection & Login
- **Action**: Open application without logging in
- **Expected**: Protected; user must log in
- **Actual**: Redirects to login page ✅

### 2. Authorized CRUD (Manager)
- **Action**: Login as manager, create, update, then delete an item
- **Expected**: All operations succeed
- **Actual**: Full CRUD works ✅

### 3. Read‑Only Denial (Reader)
- **Action**: Login as reader and try to POST directly using the API
- **Expected**: 403 Forbidden
- **Actual**: 403 returned ✅

### 4. Business Transaction & Failed Rollback
- **Action**: Execute multi‑record transaction with intentional failure
- **Expected**: Neither record is saved to the database
- **Actual**: Database remains unchanged ✅

### 5. Logout
- **Action**: Logout, then refresh the protected page
- **Expected**: User must sign in again
- **Actual**: Protected again ✅

### 6. Restart Persistence
- **Action**: Create an item, stop the server, restart the packaged jar, then reload
- **Expected**: Created item is still present
- **Actual**: Data persisted ✅
