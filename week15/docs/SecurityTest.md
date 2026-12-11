# Security Tests

1. Anonymous read → 401
2. Valid manager login → 200
3. Wrong password → login denied
4. READER read items → 200
5. READER try POST → 403
6. MANAGER POST → 200
7. Missing CSRF POST → 403
8. Logout → protected requests fail again
