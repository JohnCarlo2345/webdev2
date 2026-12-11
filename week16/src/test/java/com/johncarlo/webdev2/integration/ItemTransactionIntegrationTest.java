package com.johncarlo.webdev2.integration;

import com.johncarlo.webdev2.entity.Item;
import com.johncarlo.webdev2.repository.ItemRepository;
import com.johncarlo.webdev2.service.ItemService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ItemTransactionIntegrationTest {

    @Autowired
    private ItemService itemService;

    @Autowired
    private ItemRepository itemRepository;

    @Test
    public void multiRecordCommitsSuccessfully() {
        Item i1 = new Item(null, "Commit Item 1");
        Item i2 = new Item(null, "Commit Item 2");
        itemService.createTwoItemsWithPotentialFailure(i1, i2, false);

        assertTrue(itemRepository.findAll().stream()
                .anyMatch(x -> x.getName().equals("Commit Item 1")));
        assertTrue(itemRepository.findAll().stream()
                .anyMatch(x -> x.getName().equals("Commit Item 2")));
    }

    @Test
    public void failedTransactionRollsBackBothRecords() {
        Item r1 = new Item(null, "Rollback Item 1");
        Item r2 = new Item(null, "Rollback Item 2");

        assertThrows(RuntimeException.class, () ->
                itemService.createTwoItemsWithPotentialFailure(r1, r2, true)
        );

        assertFalse(itemRepository.findAll().stream()
                .anyMatch(x -> x.getName().equals("Rollback Item 1")));
        assertFalse(itemRepository.findAll().stream()
                .anyMatch(x -> x.getName().equals("Rollback Item 2")));
    }
}

