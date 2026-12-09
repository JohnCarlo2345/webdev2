package com.johncarlo.webdev2.controller;

import com.johncarlo.webdev2.model.Item;
import com.johncarlo.webdev2.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin
public class ItemController {
    private final ItemService svc;

    public ItemController(ItemService svc) { this.svc = svc; }

    @GetMapping
    public List<Item> getAll() { return svc.findAll(); }

    @GetMapping("/{id}")
    public Item getOne(@PathVariable Long id) { return svc.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Item create(@Valid @RequestBody Item i) { return svc.create(i); }

    @PutMapping("/{id}")
    public Item update(@PathVariable Long id, @Valid @RequestBody Item i) { return svc.update(id, i); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { svc.delete(id); }
}

