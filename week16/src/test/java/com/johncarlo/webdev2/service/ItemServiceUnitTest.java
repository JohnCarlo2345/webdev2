package com.johncarlo.webdev2.service;

import com.johncarlo.webdev2.entity.Item;
import com.johncarlo.webdev2.repository.ItemRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ItemServiceUnitTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService itemService;

    @Test
    public void saveRejectsEmptyName() {
        Item badItem = new Item(null, "");
        assertThrows(IllegalArgumentException.class, () -> itemService.save(badItem));
        verify(itemRepository, never()).save(any(Item.class));
    }

    @Test
    public void saveAcceptsValidName() {
        Item goodItem = new Item(null, "Valid Item");
        when(itemRepository.save(any(Item.class))).thenReturn(goodItem);
        Item saved = itemService.save(goodItem);
        assertNotNull(saved);
        verify(itemRepository, times(1)).save(goodItem);
    }

    @Test
    public void findByIdReturnsEmptyWhenNotFound() {
        when(itemRepository.findById(999L)).thenReturn(java.util.Optional.empty());
        assertTrue(itemService.findById(999L).isEmpty());
    }
}

