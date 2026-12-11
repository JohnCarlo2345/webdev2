# Defects

## Defect #1
- **Reproduction**: Submit an item with empty name from frontend
- **Expected**: Should reject and not save
- **Actual**: It saved to database
- **Root Cause**: Validation only existed in HTML/JS, NOT backend service
- **Fix**: Added name validation inside ItemService.save()
- **Commit**: Added validation in ItemService.java
- **Retest**: Unit test saveRejectsEmptyName now passes

## Remaining Tested Risks
No other genuine defects were found.
