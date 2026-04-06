package com.example.expensetracker.repository;

import com.example.expensetracker.model.Expense;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class ExpenseRepository {

    private final Map<Long, Expense> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    public List<Expense> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Expense> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Expense save(Expense expense) {
        if (expense.getId() == null) {
            expense.setId(sequence.getAndIncrement());
        }
        store.put(expense.getId(), expense);
        return expense;
    }

    public void deleteById(Long id) {
        store.remove(id);
    }

    public List<Expense> findByCategoryId(Long categoryId) {
        return store.values().stream()
                .filter(e -> categoryId.equals(e.getCategoryId()))
                .collect(Collectors.toList());
    }
}
