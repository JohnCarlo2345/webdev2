# Week 14 — Checklist

## ✅ Setup
- [x] Maven project with Spring Boot
- [x] 4 Dependencies: Web, JPA, Validation, MySQL
- [x] Database configured

## ✅ Categories — CRUD
- [x] Create via form → POST /api/categories → 201
- [x] List loads from GET /api/categories
- [x] Edit updates via PUT /api/categories/{id}
- [x] Delete via DELETE /api/categories/{id} → 204

## ✅ Items — CRUD
- [x] Category dropdown loads from API (not hardcoded)
- [x] Create item → POST /api/items → 201
- [x] List shows item + category name
- [x] Edit updates item → PUT /api/items/{id}
- [x] Delete item → DELETE /api/items/{id} → 204

## ✅ Validation
- [x] @NotBlank on required fields
- [x] Cannot submit empty name

## ✅ Test Results
- Create Category: ✅
- Edit Category: ✅
- Delete Category: ✅
- Create Item with Category from dropdown: ✅
- Edit Item: ✅
- Delete Item: ✅

## 📁 Files Used
- model: Category.java, Item.java
- repository: CategoryRepository.java, ItemRepository.java
- service: CategoryService.java, ItemService.java
- controller: CategoryController.java, ItemController.java
- Frontend: index.html, style.css, script.js
