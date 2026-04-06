package com.example.expensetracker.config;

import com.example.expensetracker.model.Category;
import com.example.expensetracker.model.Expense;
import com.example.expensetracker.repository.CategoryRepository;
import com.example.expensetracker.repository.ExpenseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ExpenseRepository expenseRepository;

    public DataInitializer(CategoryRepository categoryRepository, ExpenseRepository expenseRepository) {
        this.categoryRepository = categoryRepository;
        this.expenseRepository = expenseRepository;
    }

    @Override
    public void run(String... args) {
        Category food = save(category("Spesa alimentare", "Supermercato e generi alimentari", "#4CAF50"));
        Category transport = save(category("Trasporti", "Mezzi pubblici, carburante, parcheggi", "#2196F3"));
        Category utilities = save(category("Utenze", "Luce, gas, internet, telefono", "#FF9800"));
        Category leisure = save(category("Tempo libero", "Cinema, ristoranti, sport, viaggi", "#9C27B0"));
        Category education = save(category("Formazione", "Libri, corsi online, conferenze", "#00BCD4"));
        Category health = save(category("Salute", "Visite mediche, farmaci, analisi", "#F44336"));

        // January 2026
        saveExpense("Spesa supermercato", new BigDecimal("78.50"), LocalDate.of(2026, 1, 5), food, "Carta");
        saveExpense("Abbonamento autobus mensile", new BigDecimal("45.00"), LocalDate.of(2026, 1, 10), transport, "Carta");
        saveExpense("Bolletta luce", new BigDecimal("92.30"), LocalDate.of(2026, 1, 15), utilities, "Bonifico");
        saveExpense("Cena fuori", new BigDecimal("38.00"), LocalDate.of(2026, 1, 20), leisure, "Contanti");
        saveExpense("Libro: Spring Boot in Action", new BigDecimal("42.90"), LocalDate.of(2026, 1, 25), education, "Carta");

        // February 2026
        saveExpense("Spesa supermercato", new BigDecimal("65.20"), LocalDate.of(2026, 2, 3), food, "Carta");
        saveExpense("Visita medica specialistica", new BigDecimal("120.00"), LocalDate.of(2026, 2, 8), health, "Carta");
        saveExpense("Bolletta gas", new BigDecimal("74.60"), LocalDate.of(2026, 2, 12), utilities, "Bonifico");
        saveExpense("Cinema e cena", new BigDecimal("28.50"), LocalDate.of(2026, 2, 18), leisure, "Contanti");
        saveExpense("Corso online Angular", new BigDecimal("29.00"), LocalDate.of(2026, 2, 22), education, "Carta");

        // March 2026
        saveExpense("Spesa supermercato", new BigDecimal("82.15"), LocalDate.of(2026, 3, 2), food, "Carta");
        saveExpense("Carburante", new BigDecimal("55.00"), LocalDate.of(2026, 3, 10), transport, "Carta");
        saveExpense("Bolletta internet", new BigDecimal("28.90"), LocalDate.of(2026, 3, 15), utilities, "Addebito diretto");
        saveExpense("Farmaci", new BigDecimal("18.40"), LocalDate.of(2026, 3, 20), health, "Contanti");

        // April 2026
        saveExpense("Palestra mensile", new BigDecimal("40.00"), LocalDate.of(2026, 4, 1), leisure, "Carta");
        saveExpense("Spesa supermercato", new BigDecimal("71.80"), LocalDate.of(2026, 4, 3), food, "Carta");
    }

    private Category save(Category category) {
        return categoryRepository.save(category);
    }

    private Category category(String name, String description, String color) {
        return new Category(null, name, description, color, true);
    }

    private void saveExpense(String title, BigDecimal amount, LocalDate date,
                              Category category, String paymentMethod) {
        Expense expense = new Expense();
        expense.setTitle(title);
        expense.setAmount(amount);
        expense.setExpenseDate(date);
        expense.setCategoryId(category.getId());
        expense.setCategoryName(category.getName());
        expense.setPaymentMethod(paymentMethod);
        expenseRepository.save(expense);
    }
}
