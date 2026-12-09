package com.johncarlo.webdev2.service;

import com.johncarlo.webdev2.model.Item;
import com.johncarlo.webdev2.model.Category;
import com.johncarlo.webdev2.repository.ItemRepository;
import com.johncarlo.webdev2.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ItemService {
    private final ItemRepository itemRepo;
    private final CategoryRepository catRepo;

    public ItemService(ItemRepository itemRepo, CategoryRepository catRepo) {
        this.itemRepo = itemRepo;
        this.catRepo = catRepo;
    }

    public List<Item> findAll() { return itemRepo.findAll(); }
    public Item findById(Long id) { return itemRepo.findById(id).orElse(null); }
    public Item create(Item item) {
        Category cat = catRepo.findById(item.getCategory().getId()).orElse(null);
        item.setCategory(cat);
        return itemRepo.save(item);
    }
    public Item update(Long id, Item item) {
        Item existing = findById(id);
        existing.setName(item.getName());
        existing.setDescription(item.getDescription());
        existing.setCategory(catRepo.findById(item.getCategory().getId()).orElse(null));
        return itemRepo.save(existing);
    }
    public void delete(Long id) { itemRepo.deleteById(id); }
}

