package com.johncarlo.webdev2.controller;

import com.johncarlo.webdev2.model.Category;
import com.johncarlo.webdev2.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin
public class CategoryController {
    private final CategoryService svc;

    public CategoryController(CategoryService svc) { this.svc = svc; }

    @GetMapping
    public List<Category> getAll() { return svc.findAll(); }

    @GetMapping("/{id}")
    public Category getOne(@PathVariable Long id) { return svc.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Category create(@Valid @RequestBody Category c) { return svc.create(c); }

    @PutMapping("/{id}")
    public Category update(@PathVariable Long id, @Valid @RequestBody Category c) { return svc.update(id, c); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { svc.delete(id); }
}

