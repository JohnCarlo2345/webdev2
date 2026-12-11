package com.johncarlo.webdev2.service;

import com.johncarlo.webdev2.entity.Item;
import com.johncarlo.webdev2.repository.ItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<Item> findAll() {
        return itemRepository.findAll();
    }

    public Optional<Item> findById(Long id) {
        return itemRepository.findById(id);
    }

    @Transactional
    public Item save(Item item) {
        if(item.getName() == null || item.getName().trim().isEmpty()){
            throw new IllegalArgumentException("Item name cannot be empty");
        }
        return itemRepository.save(item);
    }

    @Transactional
    public void delete(Long id) {
        itemRepository.deleteById(id);
    }

    // multi‑record transaction for rollback test
    @Transactional
    public void createTwoItemsWithPotentialFailure(Item first, Item second, boolean shouldFail) {
        itemRepository.save(first);
        if(shouldFail) {
            throw new RuntimeException("Intentional transaction failure");
        }
        itemRepository.save(second);
    }
}

