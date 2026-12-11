# Week 15 Lecture

## Authentication vs Authorization
Authentication determines who the requester is.
Authorization determines what that person may do.

## Roles & Permission Matrix
| Role    | Read  | Create | Update | Delete |
|---------|-------|--------|--------|--------|
| READER  | ✅   | ❌     |❌      |❌     |
| MANAGER | ✅   | ✅     | ✅     |✅     |

## Password Handling
Passwords are stored using BCryptPasswordEncoder.
No plaintext passwords are stored in the database.

## Session and CSRF
This project uses server-side session authentication.
A CSRF token is fetched before every state-changing request.
