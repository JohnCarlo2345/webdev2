package com.johncarlo.webdev2;

import com.johncarlo.webdev2.entity.Item;
import com.johncarlo.webdev2.entity.Role;
import com.johncarlo.webdev2.entity.User;
import com.johncarlo.webdev2.repository.ItemRepository;
import com.johncarlo.webdev2.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DemoDataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ItemRepository itemRepository;
    private final PasswordEncoder passwordEncoder;

    public DemoDataLoader(UserRepository userRepository, ItemRepository itemRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.itemRepository = itemRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("reader").isEmpty()) {
            User reader = new User();
            reader.setUsername("reader");
            reader.setPassword(passwordEncoder.encode("reader123"));
            reader.setRole(Role.READER);
            userRepository.save(reader);
        }

        if (userRepository.findByUsername("manager").isEmpty()) {
            User manager = new User();
            manager.setUsername("manager");
            manager.setPassword(passwordEncoder.encode("manager123"));
            manager.setRole(Role.MANAGER);
            userRepository.save(manager);
        }

        if (itemRepository.count() == 0) {
            Item item1 = new Item(null, "Sample Item 1");
            Item item2 = new Item(null, "Sample Item 2");
            itemRepository.save(item1);
            itemRepository.save(item2);
        }
    }
}

