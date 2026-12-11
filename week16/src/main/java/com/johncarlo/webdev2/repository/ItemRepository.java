package com.johncarlo.webdev2.repository;

import com.yourpackage.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}

