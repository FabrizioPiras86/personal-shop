package com.example.expensetracker.repository;

import com.example.expensetracker.model.Category;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CategoryRepository {

    private final Map<Long, Category> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    public List<Category> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Category> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Category save(Category category) {
        if (category.getId() == null) {
            category.setId(sequence.getAndIncrement());
        }
        store.put(category.getId(), category);
        return category;
    }

    public void deleteById(Long id) {
        store.remove(id);
    }

    public boolean existsById(Long id) {
        return store.containsKey(id);
    }
}
