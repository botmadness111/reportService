package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.model.Item;
import org.example.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {
    private final ItemRepository repository;

    public List<Item> get() {
        return repository.findAll();
    }

    public void update(Item item) {
        repository.save(item);
    }
}
