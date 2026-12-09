package com.johncarlo.webdev2.service;

import com.johncarlo.webdev2.model.Category;
import com.johncarlo.webdev2.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CategoryService {
    private final CategoryRepository repo;

    public CategoryService(CategoryRepository repo) { this.repo = repo; }

    public List<Category> findAll() { return repo.findAll(); }
    public Category findById(Long id) { return repo.findById(id).orElse(null); }
    public Category create(Category c) { return repo.save(c); }
    public Category update(Long id, Category c) {
        Category existing = findById(id);
        existing.setName(c.getName());
        return repo.save(existing);
    }
    public void delete(Long id) { repo.deleteById(id); }
}
