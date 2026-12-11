# Week17 User Guide

## Roles
- **READER**: Can view the list of items only. Cannot create, update, or delete.
- **MANAGER**: Full CRUD — can view, create, update, and delete items.

## Main Screens
1. **Login Page**: User must log in before accessing the item manager.
2. **Item Manager Page**:
   - Text input for creating new items
   - List showing all saved items
   - Logout button

## Supported Workflows
1. Manager logs in → creates a new item
2. Manager logs in → updates an existing item
3. Manager logs in → deletes an item
4. Reader logs in → can only view the list (create button is hidden)
5. Any user clicks Logout → protected content is no longer accessible
6. Attempting to submit an empty item name is rejected by the backend

## Validation
- Item name cannot be empty.
